package app.likeeviewer;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * Experimental bridge to the YYService bundled in the original Likee APK.
 * This class is compiled into an additional DEX when Viewer is rebased on
 * the original APK. It never reads or logs token contents.
 */
public final class OriginalSdkBridge {
    private static volatile Object listener;
    private static volatile boolean requested;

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
                        boolean ok = args != null && args.length > 0 && Boolean.TRUE.equals(args[0]);
                        Diag.add("Original YYService bind callback: " + (ok ? "connected" : "failed"));
                    }
                    if ("toString".equals(method.getName())) return "LikeeViewerYYServiceCallback";
                    if ("hashCode".equals(method.getName())) return System.identityHashCode(proxy);
                    if ("equals".equals(method.getName())) return proxy == (args == null ? null : args[0]);
                    return null;
                }
            });
            callback.getClassLoader();
            globals.getMethod("q", callback).invoke(null, listener);
            globals.getMethod("C").invoke(null);
            Diag.add("Original YYService bind requested");
        } catch (Throwable e) {
            Diag.add("Original YYService bridge unavailable: " + e.getClass().getSimpleName());
        }
    }
}
