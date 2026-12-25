package app.likeeviewer;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Runtime bridge to the original Likee SDK bundled in the base APK.
 * It never reads or logs token contents; only server-returned media URLs
 * are passed to the Viewer player.
 */
public final class OriginalSdkBridge {
    public interface VideoResult {
        void onResult(String url, String error);
    }

    private static volatile Object listener;
    private static volatile boolean requested;
    private static volatile boolean serviceBound;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private OriginalSdkBridge() {}

    public static synchronized void bind() {
        if (requested) return;
        requested = true;
        try {
            final Class<?> globals = Class.forName("video.like.vbs");
            final Class<?> callback = Class.forName("video.like.vbs$c");
            listener = Proxy.newProxyInstance(callback.getClassLoader(),
                    new Class<?>[]{callback}, new InvocationHandler() {
                @Override public Object invoke(Object proxy, Method method, Object[] args) {
                    if ("onYYServiceBound".equals(method.getName())) {
                        serviceBound = args != null && args.length > 0 && Boolean.TRUE.equals(args[0]);
                        Diag.add("Original YYService bind callback: " + (serviceBound ? "connected" : "failed"));
                    }
                    if ("toString".equals(method.getName())) return "LikeeViewerYYServiceCallback";
                    if ("hashCode".equals(method.getName())) return System.identityHashCode(proxy);
                    if ("equals".equals(method.getName())) return proxy == (args == null ? null : args[0]);
                    return defaultValue(method.getReturnType());
                }
            });
            globals.getMethod("q", callback).invoke(null, listener);
            globals.getMethod("C").invoke(null);
            serviceBound = isServiceBound();
            Diag.add("Original YYService bind requested");

            Class<?> profileCallback = Class.forName("video.like.b0d");
            Diag.add("Original profile callback: interface=" + profileCallback.isInterface());
            for (Method method : profileCallback.getMethods()) {
                Diag.add("Profile callback method: " + method.getName() + " args=" + method.getParameterTypes().length);
            }
        } catch (Throwable e) {
            requested = false;
            Diag.add("Original YYService bridge unavailable: " + e.getClass().getSimpleName());
        }
    }

    public static void resolveProfileVideo(final String uid, final String postId, final VideoResult result) {
        if (uid == null || !uid.matches("\\d+") || postId == null || !postId.matches("\\d+")) {
            notifyResult(result, null, "Invalid profile uid or post id");
            return;
        }
        awaitService(uid, postId, result, 0);
    }

    private static void awaitService(final String uid, final String postId, final VideoResult result, final int attempt) {
        if (isServiceBound()) {
            requestPage(uid, postId, 0L, 0, null, result);
            return;
        }
        if (attempt >= 20) {
            notifyResult(result, null, "Original YYService did not connect");
            return;
        }
        MAIN.postDelayed(new Runnable() {
            @Override public void run() {
                awaitService(uid, postId, result, attempt + 1);
            }
        }, 500L);
    }

    private static boolean isServiceBound() {
        if (serviceBound) return true;
        try {
            Class<?> globals = Class.forName("video.like.vbs");
            Object value = globals.getMethod("W").invoke(null);
            serviceBound = Boolean.TRUE.equals(value);
        } catch (Throwable ignored) {
        }
        return serviceBound;
    }

    private static void requestPage(final String uid, final String targetPostId,
                                    final long cursor, final int page, final String reserve,
                                    final VideoResult result) {
        try {
            final Class<?> uidClass = Class.forName("sg.bigo.live.uid.Uid");
            final Object uidObject = uidClass.getMethod("from", long.class)
                    .invoke(null, Long.parseLong(uid));
            final Class<?> callbackClass = Class.forName("video.like.b0d");
            if (!callbackClass.isInterface()) {
                notifyResult(result, null, "Original profile callback is not an interface");
                return;
            }

            final AtomicBoolean handled = new AtomicBoolean(false);
            Object callback = Proxy.newProxyInstance(callbackClass.getClassLoader(),
                    new Class<?>[]{callbackClass}, new InvocationHandler() {
                @Override public Object invoke(Object proxy, Method method, Object[] args) {
                    String name = method.getName();
                    if ("toString".equals(name)) return "LikeeViewerProfileVideoCallback";
                    if ("hashCode".equals(name)) return System.identityHashCode(proxy);
                    if ("equals".equals(name)) return proxy == (args == null ? null : args[0]);
                    if ("asBinder".equals(name)) return null;

                    // The original b0d contract is: y(int errorCode), z(byte status,
                    // ArrayList<VideoPost> posts, HashMap<String,String> extras).
                    // Do not wait for a timeout when the SDK has already reported y(code).
                    if ("y".equals(name)) {
                        int code = (args != null && args.length > 0 && args[0] instanceof Number)
                                ? ((Number) args[0]).intValue() : -1;
                        if (handled.compareAndSet(false, true)) {
                            Diag.add("Original profile RPC error callback: code=" + code);
                            notifyResult(result, null, "Original profile RPC error code " + code);
                        }
                        return defaultValue(method.getReturnType());
                    }

                    if ("z".equals(name)) {
                        List<?> posts = (args != null && args.length > 1 && args[1] instanceof List)
                                ? (List<?>) args[1] : java.util.Collections.emptyList();
                        if (handled.compareAndSet(false, true)) {
                            Diag.add("Original profile RPC success callback: posts=" + posts.size());
                            String nextCursor = null;
                            for (Object post : posts) {
                                if (post == null) continue;
                                long id = readLong(post, "z");
                                if (id > 0) nextCursor = String.valueOf(id);
                                if (id > 0 && targetPostId.equals(String.valueOf(id))) {
                                    String url = readVideoUrl(post);
                                    if (isHttps(url)) {
                                        String host = Uri.parse(url).getHost();
                                        Diag.add("Original profile RPC returned server video URL for post "
                                                + targetPostId + (host == null ? "" : " from " + host));
                                        notifyResult(result, url, null);
                                    } else {
                                        notifyResult(result, null,
                                                "Original server response has no HTTPS video_url for this post");
                                    }
                                    return defaultValue(method.getReturnType());
                                }
                            }

                            // Match the original puller's pagination metadata. It prefers
                            // otherVal.next_postid over the last post ID and stops at is_end=1.
                            boolean isEnd = false;
                            String nextReserve = null;
                            if (args != null && args.length > 2 && args[2] instanceof java.util.Map) {
                                java.util.Map<?, ?> extras = (java.util.Map<?, ?>) args[2];
                                Object serverCursor = extras.get("next_postid");
                                if (serverCursor != null && String.valueOf(serverCursor).matches("\\d+")) {
                                    nextCursor = String.valueOf(serverCursor);
                                }
                                isEnd = "1".equals(String.valueOf(extras.get("is_end")));
                                Object serverReserve = extras.get("reserve");
                                if (serverReserve != null) nextReserve = String.valueOf(serverReserve);
                            }

                            if (!isEnd && !posts.isEmpty() && page < 9 && nextCursor != null
                                    && !nextCursor.equals(String.valueOf(cursor))) {
                                requestPage(uid, targetPostId, Long.parseLong(nextCursor), page + 1, nextReserve, result);
                            } else {
                                notifyResult(result, null,
                                        "Post not found in original profile response (pages=" + (page + 1)
                                                + (isEnd ? ", server end" : "") + ")");
                            }
                        }
                        return defaultValue(method.getReturnType());
                    }

                    return defaultValue(method.getReturnType());
                }
            });

            MAIN.postDelayed(new Runnable() {
                @Override public void run() {
                    if (handled.compareAndSet(false, true)) {
                        Diag.add("Original profile RPC callback timeout: page=" + (page + 1));
                        notifyResult(result, null, "Original profile RPC callback timed out");
                    }
                }
            }, 15000L);

            Class<?> manager = Class.forName("sg.bigo.live.manager.video.x");
            Method request = manager.getMethod("W", boolean.class, uidClass, byte.class,
                    boolean.class, int.class, long.class, String.class, String.class,
                    String.class, callbackClass);
            // UserPostVideosListFragment selects UserVideoPuller (i0): tabType=0, count=30.
            request.invoke(null, false, uidObject, (byte) 0, false, 30, cursor,
                    null, reserve, null, callback);
            Diag.add("Original profile RPC requested: uid=" + uid + ", page=" + (page + 1));
        } catch (Throwable e) {
            Throwable cause = e;
            if (e instanceof java.lang.reflect.InvocationTargetException
                    && ((java.lang.reflect.InvocationTargetException) e).getCause() != null) {
                cause = ((java.lang.reflect.InvocationTargetException) e).getCause();
            }
            Diag.add("Original profile RPC unavailable: " + cause.getClass().getSimpleName());
            notifyResult(result, null, "Original profile RPC failed: " + cause.getClass().getSimpleName());
        }
    }

    private static List<?> findPostList(Object[] args) {
        if (args == null) return null;
        for (Object arg : args) {
            if (arg instanceof List) {
                List<?> list = (List<?>) arg;
                if (list.isEmpty()) return list;
                Object first = list.get(0);
                if (first != null && "m.x.common.pdata.VideoPost".equals(first.getClass().getName())) return list;
            }
        }
        return null;
    }

    private static long readLong(Object object, String fieldName) {
        try {
            Field field = object.getClass().getField(fieldName);
            Object value = field.get(object);
            return value instanceof Number ? ((Number) value).longValue() : 0L;
        } catch (Throwable ignored) {
            return 0L;
        }
    }

    private static String readVideoUrl(Object object) {
        String url = readString(object, "h"); // VideoPost.video_url
        if (url.length() > 0) return url;
        try {
            Object value = object.getClass().getField("n").get(object); // VideoPost.urls
            if (value instanceof List) {
                for (Object item : (List<?>) value) {
                    if (item instanceof String && ((String) item).startsWith("https://")) return (String) item;
                }
            }
        } catch (Throwable ignored) {
        }
        return readString(object, "j"); // VideoPost.video_water_url
    }

    private static String readString(Object object, String fieldName) {
        try {
            Object value = object.getClass().getField(fieldName).get(object);
            return value == null ? "" : String.valueOf(value);
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static boolean isHttps(String value) {
        if (value == null || value.length() == 0) return false;
        Uri uri = Uri.parse(value);
        return "https".equalsIgnoreCase(uri.getScheme()) && uri.getHost() != null;
    }

    private static void notifyResult(final VideoResult result, final String url, final String error) {
        if (result == null) return;
        MAIN.post(new Runnable() {
            @Override public void run() {
                result.onResult(url, error);
            }
        });
    }

    private static Object defaultValue(Class<?> type) {
        if (type == Void.TYPE) return null;
        if (type == Boolean.TYPE) return Boolean.FALSE;
        if (type == Byte.TYPE) return Byte.valueOf((byte) 0);
        if (type == Short.TYPE) return Short.valueOf((short) 0);
        if (type == Integer.TYPE) return Integer.valueOf(0);
        if (type == Long.TYPE) return Long.valueOf(0L);
        if (type == Float.TYPE) return Float.valueOf(0f);
        if (type == Double.TYPE) return Double.valueOf(0d);
        if (type == Character.TYPE) return Character.valueOf((char) 0);
        return null;
    }
}
