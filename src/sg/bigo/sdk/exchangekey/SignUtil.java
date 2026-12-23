package sg.bigo.sdk.exchangekey;

import android.content.Context;

/** JNI-compatible bridge to the signer shipped in the hash-verified Likee 5.52.1 APK. */
public final class SignUtil {
    private static boolean initialized;

    static {
        System.loadLibrary("c++_shared");
        System.loadLibrary("exchangekey");
    }

    private SignUtil() {}

    private static native void setContext(Context context);
    private static native void setUseOldSign(boolean enabled);
    public static native byte[] sign2(byte[] input);
    public static native int getSignVersion();
    public static native int getSignLen();

    public static synchronized void initialize(Context context, boolean oldSignMode) {
        if (initialized) return;
        if (context == null) throw new IllegalArgumentException("context == null");
        setContext(context.getApplicationContext());
        setUseOldSign(oldSignMode);
        initialized = true;
    }

    public static void setOldSignMode(boolean enabled) {
        if (!initialized) throw new IllegalStateException("SignUtil is not initialized");
        setUseOldSign(enabled);
    }

    public static byte[] sign(byte[] input) {
        if (!initialized) throw new IllegalStateException("SignUtil.initialize() must be called first");
        if (input == null) throw new IllegalArgumentException("input == null");
        byte[] result = sign2(input);
        if (result == null || result.length == 0) {
            throw new IllegalStateException("Original Likee signer returned an empty signature");
        }
        return result;
    }

    public static boolean isInitialized() {
        return initialized;
    }
}
