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

    /** Exact wire encoding used by Likee's video.like.mnq.y(int, byte[]): lowercase hex. */
    public static String toHex(byte[] bytes) {
        if (bytes == null) throw new IllegalArgumentException("bytes == null");
        StringBuilder out = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) {
            int b = value & 0xff;
            if (b < 16) out.append('0');
            out.append(Integer.toHexString(b));
        }
        return out.toString();
    }

    /** Runs the original signer and applies the same byte-to-string conversion as Likee. */
    public static String signHex(byte[] input) {
        return toHex(sign(input));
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
