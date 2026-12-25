package app.likeeviewer;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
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
                            String status = (args != null && args.length > 0 && args[0] instanceof Number)
                                    ? String.valueOf(((Number) args[0]).intValue()) : "unknown";
                            Diag.add("Original profile RPC success callback: status=" + status
                                    + ", posts=" + posts.size()
                                    + ", extras=" + describeExtras(args));
                            String nextCursor = null;
                            for (Object post : posts) {
                                if (post == null) continue;
                                long id = readLong(post, "z");
                                if (id > 0) nextCursor = String.valueOf(id);
                                if (id > 0 && targetPostId.equals(String.valueOf(id))) {
                                    String url = readVideoUrl(post);
                                    if (isHttpMediaUrl(url)) {
                                        String playableUrl = toHttps(url);
                                        String host = Uri.parse(playableUrl).getHost();
                                        if (!isHttps(url)) {
                                            Diag.add("Original profile RPC media URL uses HTTP; retrying same server URL over HTTPS");
                                        }
                                        Diag.add("Original profile RPC returned server video URL for post "
                                                + targetPostId + (host == null ? "" : " from " + host));
                                        notifyResult(result, playableUrl, null);
                                    } else {
                                        Diag.add("Original profile RPC matched post; media fields: "
                                                + describeMediaFields(post));
                                        Diag.add("Original profile RPC media structure: "
                                                + describeMediaStructure(post));
                                        notifyResult(result, null,
                                                "Original server response has no HTTPS video URL in VideoPost media fields");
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

            Diag.add("Original profile RPC dispatch: page=" + (page + 1)
                    + ", thread=" + Thread.currentThread().getName()
                    + ", cursor=" + (cursor == 0L ? "initial" : "continuation"));
            MAIN.postDelayed(new Runnable() {
                @Override public void run() {
                    if (handled.compareAndSet(false, true)) {
                        Diag.add("Original profile RPC callback timeout: page=" + (page + 1)
                                + ", waitedMs=30000");
                        notifyResult(result, null, "Original profile RPC callback timed out after 30 seconds");
                    }
                }
            }, 30000L);

            Class<?> manager = Class.forName("sg.bigo.live.manager.video.x");
            Method request = manager.getMethod("W", boolean.class, uidClass, byte.class,
                    boolean.class, int.class, long.class, String.class, String.class,
                    String.class, callbackClass);
            // UserPostVideosListFragment selects UserVideoPuller (i0): tabType=0, count=30.
            request.invoke(null, false, uidObject, (byte) 0, false, 30, cursor,
                    null, reserve, null, callback);
            Diag.add("Original profile RPC requested: uid=" + uid + ", page=" + (page + 1)
                    + ", invokeReturned=true");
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
        // VideoPost inherits/shadows obfuscated media fields in some SDK builds.
        // Never use a single-name lookup: it may return a null/Boolean field
        // from the subclass while the populated String/List lives in a superclass.
        List<Field> fields = allFields(object.getClass());
        for (Field field : fields) {
            if (!"h".equals(field.getName())) continue;
            try {
                field.setAccessible(true);
                Object value = field.get(object);
                if (value instanceof String && isHttpMediaUrl((String) value)) return (String) value;
            } catch (Throwable ignored) { }
        }
        for (Field field : fields) {
            if (!"n".equals(field.getName())) continue;
            try {
                field.setAccessible(true);
                Object value = field.get(object);
                String url = findMediaUrl(value, "urls", 0,
                        new IdentityHashMap<Object, Boolean>(), new int[]{0});
                if (isHttpMediaUrl(url)) return url;
            } catch (Throwable ignored) { }
        }
        for (Field field : fields) {
            if (!"j".equals(field.getName())) continue;
            try {
                field.setAccessible(true);
                Object value = field.get(object);
                if (value instanceof String && isHttps((String) value)) return (String) value;
            } catch (Throwable ignored) { }
        }
        for (Field field : fields) {
            String name = field.getName().toLowerCase(java.util.Locale.ROOT);
            if (!mediaName(name) || name.equals("h") || name.equals("j") || name.equals("n")
                    || Modifier.isStatic(field.getModifiers())) continue;
            try {
                field.setAccessible(true);
                String url = findMediaUrl(field.get(object), name, 0,
                        new IdentityHashMap<Object, Boolean>(), new int[]{0});
                if (isHttps(url)) return url;
            } catch (Throwable ignored) { }
        }
        return "";
    }

    private static String findMediaUrl(Object value, String path, int depth,
                                       IdentityHashMap<Object, Boolean> seen, int[] count) {
        if (value == null || depth > 5 || count[0]++ > 500) return "";
        if (value instanceof String) {
            String candidate = (String) value;
            return isHttpMediaUrl(candidate) && (path.startsWith("urls") || mediaName(path)) ? candidate : "";
        }
        Class<?> type = value.getClass();
        if (type.isPrimitive() || value instanceof Number || value instanceof Boolean
                || value instanceof Character || value instanceof Enum<?>) return "";
        if (seen.put(value, Boolean.TRUE) != null) return "";
        if (value instanceof Map) {
            for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
                String key = String.valueOf(entry.getKey()).toLowerCase(java.util.Locale.ROOT);
                if (mediaName(key) || path.startsWith("urls")) {
                    String found = findMediaUrl(entry.getValue(), path + "." + key, depth + 1, seen, count);
                    if (found.length() > 0) return found;
                }
            }
            return "";
        }
        if (value instanceof Iterable) {
            for (Object item : (Iterable<?>) value) {
                String found = findMediaUrl(item, path, depth + 1, seen, count);
                if (found.length() > 0) return found;
            }
            return "";
        }
        if (type.isArray()) {
            for (int i = 0; i < Array.getLength(value); i++) {
                String found = findMediaUrl(Array.get(value, i), path, depth + 1, seen, count);
                if (found.length() > 0) return found;
            }
            return "";
        }
        for (Field field : allFields(type)) {
            if (Modifier.isStatic(field.getModifiers())) continue;
            String name = field.getName().toLowerCase(java.util.Locale.ROOT);
            if (!mediaName(name) && !path.startsWith("urls")) continue;
            try {
                field.setAccessible(true);
                String found = findMediaUrl(field.get(value), path + "." + name, depth + 1, seen, count);
                if (found.length() > 0) return found;
            } catch (Throwable ignored) { }
        }
        return "";
    }

    private static boolean mediaName(String name) {
        return name != null && (name.contains("video") || name.contains("media") || name.contains("url")
                || name.contains("play") || name.contains("stream") || name.contains("source")
                || name.contains("quality") || name.contains("download"));
    }

    private static List<Field> allFields(Class<?> type) {
        java.util.ArrayList<Field> fields = new java.util.ArrayList<Field>();
        for (Class<?> c = type; c != null && c != Object.class; c = c.getSuperclass()) {
            try { for (Field field : c.getDeclaredFields()) fields.add(field); } catch (Throwable ignored) { }
        }
        return fields;
    }

    private static Object readFieldValue(Object object, String fieldName) {
        if (object == null) return null;
        for (Field field : allFields(object.getClass())) {
            if (!fieldName.equals(field.getName())) continue;
            try { field.setAccessible(true); return field.get(object); } catch (Throwable ignored) { return null; }
        }
        return null;
    }

    private static String describeMediaFields(Object object) {
        StringBuilder out = new StringBuilder();
        for (Field field : allFields(object.getClass())) {
            String name = field.getName().toLowerCase(java.util.Locale.ROOT);
            if (!mediaName(name) && !name.equals("h") && !name.equals("j") && !name.equals("n")) continue;
            if (Modifier.isStatic(field.getModifiers())) continue;
            if (out.length() > 0) out.append(", ");
            out.append(field.getDeclaringClass().getSimpleName()).append(".").append(name).append("=");
            try {
                field.setAccessible(true); Object value = field.get(object);
                if (value == null) out.append("null");
                else if (value instanceof String) {
                    String s = (String) value;
                    out.append("String(len=").append(s.length()).append(",https=").append(isHttps(s))
                            .append(",json=").append(s.trim().startsWith("{") || s.trim().startsWith("["))
                            .append(")");
                } else if (value instanceof Collection) {
                    Collection<?> items = (Collection<?>) value;
                    out.append(value.getClass().getSimpleName()).append("(size=").append(items.size());
                    if (!items.isEmpty() && items.iterator().next() != null)
                        out.append(",item=").append(items.iterator().next().getClass().getName());
                    out.append(")");
                } else if (value instanceof Map) out.append(value.getClass().getSimpleName()).append("(size=").append(((Map<?, ?>) value).size()).append(")");
                else out.append(value.getClass().getName());
            } catch (Throwable e) { out.append("inaccessible"); }
        }
        return out.length() == 0 ? "no visible media fields" : out.toString();
    }

    private static String describeExtras(Object[] args) {
        if (args == null || args.length < 3 || !(args[2] instanceof Map)) return "none";
        Map<?, ?> map = (Map<?, ?>) args[2];
        return "keys=" + map.keySet();
    }

    // Describe runtime shape only; never log media contents, signed URLs or tokens.
    private static String describeMediaStructure(Object post) {
        StringBuilder out = new StringBuilder();
        int[] budget = new int[]{0};
        for (Field field : allFields(post.getClass())) {
            if (!"h".equals(field.getName()) && !"n".equals(field.getName())
                    && !"j".equals(field.getName())) continue;
            if (Modifier.isStatic(field.getModifiers())) continue;
            try {
                field.setAccessible(true);
                Object value = field.get(post);
                if (out.length() > 0) out.append("; ");
                out.append(field.getDeclaringClass().getSimpleName()).append(".")
                        .append(field.getName()).append(":");
                describeShape(value, out, 0, budget);
            } catch (Throwable ignored) {
                if (out.length() > 0) out.append("; ");
                out.append(field.getName()).append(":inaccessible");
            }
        }
        return out.length() == 0 ? "no h/n/j fields" : out.toString();
    }

    private static void describeShape(Object value, StringBuilder out, int depth, int[] budget) {
        if (budget[0]++ > 80) { out.append("limit"); return; }
        if (value == null) { out.append("null"); return; }
        if (value instanceof String) {
            String s = ((String) value).trim();
            out.append("String(len=").append(s.length())
                    .append(",scheme=").append(Uri.parse(s).getScheme())
                    .append(",json=").append(s.startsWith("{") || s.startsWith("["))
                    .append(")");
            return;
        }
        if (value instanceof Number || value instanceof Boolean || value instanceof Character
                || value.getClass().isEnum()) {
            out.append(value.getClass().getSimpleName()); return;
        }
        if (depth >= 3) { out.append(value.getClass().getName()); return; }
        if (value instanceof Collection) {
            Collection<?> list = (Collection<?>) value;
            out.append(value.getClass().getSimpleName()).append("(size=").append(list.size()).append(")[");
            int n = 0;
            for (Object item : list) {
                if (n++ >= 3) { out.append("..."); break; }
                if (n > 1) out.append(",");
                describeShape(item, out, depth + 1, budget);
            }
            out.append("]"); return;
        }
        if (value instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) value;
            out.append(value.getClass().getSimpleName()).append("(keys=").append(map.keySet()).append(")");
            return;
        }
        out.append(value.getClass().getName()).append("{");
        int n = 0;
        for (Field nested : allFields(value.getClass())) {
            if (Modifier.isStatic(nested.getModifiers())) continue;
            if (n++ >= 8) { out.append("..."); break; }
            if (n > 1) out.append(",");
            out.append(nested.getName()).append("=");
            try {
                nested.setAccessible(true);
                Object nestedValue = nested.get(value);
                if (nestedValue instanceof String) {
                    String s = ((String) nestedValue).trim();
                    out.append("String(len=").append(s.length()).append(",scheme=")
                            .append(Uri.parse(s).getScheme()).append(")");
                } else if (nestedValue == null) out.append("null");
                else out.append(nestedValue.getClass().getSimpleName());
            } catch (Throwable ignored) { out.append("inaccessible"); }
        }
        out.append("}");
    }

    private static String readString(Object object, String fieldName) {
        Object value = readFieldValue(object, fieldName);
        return value == null ? "" : String.valueOf(value);
    }
    private static boolean isHttpMediaUrl(String value) {
        if (value == null || value.length() == 0) return false;
        Uri uri = Uri.parse(value);
        String scheme = uri.getScheme();
        return ("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme))
                && uri.getHost() != null;
    }

    private static String toHttps(String value) {
        if (!isHttpMediaUrl(value)) return "";
        Uri uri = Uri.parse(value);
        if ("https".equalsIgnoreCase(uri.getScheme())) return value;
        return uri.buildUpon().scheme("https").build().toString();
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
