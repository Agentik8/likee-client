package app.likeeviewer;

import android.content.*;
import android.security.keystore.*;
import android.util.Base64;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;

/** Ключ сессии на диске только в зашифрованном виде, ключ шифрования лежит в Android Keystore. */
class Session {
    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("session", Context.MODE_PRIVATE);
    }

    private static SecretKey key() throws Exception {
        KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        SecretKey k = (SecretKey) ks.getKey("session", null);
        if (k != null) return k;
        KeyGenerator g = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
        g.init(new KeyGenParameterSpec.Builder("session", KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build());
        return g.generateKey();
    }

    /** Случайный идентификатор установки, не связан с телефоном. */
    static String device(Context c) {
        String d = prefs(c).getString("device", null);
        if (d == null) {
            byte[] b = new byte[8];
            new SecureRandom().nextBytes(b);
            StringBuilder s = new StringBuilder();
            for (byte x : b) s.append(String.format("%02x", x & 255));
            d = s.toString();
            prefs(c).edit().putString("device", d).apply();
        }
        return d;
    }

    static void save(Context c, String uid, String token) throws Exception {
        Cipher x = Cipher.getInstance("AES/GCM/NoPadding");
        x.init(Cipher.ENCRYPT_MODE, key());
        byte[] data = x.doFinal(token.getBytes("UTF-8"));
        prefs(c).edit().putString("uid", uid)
                .putString("iv", Base64.encodeToString(x.getIV(), Base64.NO_WRAP))
                .putString("token", Base64.encodeToString(data, Base64.NO_WRAP)).apply();
        Api.session(uid, token, device(c));
    }

    static void saveInterApiKey(Context c, String value) throws Exception {
        if (value == null || value.trim().length() == 0) {
            prefs(c).edit().remove("interapi_iv").remove("interapi_key").apply();
            Api.setInterApiKey("");
            return;
        }
        Cipher x = Cipher.getInstance("AES/GCM/NoPadding");
        x.init(Cipher.ENCRYPT_MODE, key());
        byte[] encrypted = x.doFinal(value.trim().getBytes("UTF-8"));
        prefs(c).edit().putString("interapi_iv", Base64.encodeToString(x.getIV(), Base64.NO_WRAP))
                .putString("interapi_key", Base64.encodeToString(encrypted, Base64.NO_WRAP)).apply();
        Api.setInterApiKey(value.trim());
    }

    private static void restoreInterApiKey(Context c) {
        try {
            String encrypted = prefs(c).getString("interapi_key", null);
            String iv = prefs(c).getString("interapi_iv", null);
            if (encrypted == null || iv == null) { Api.setInterApiKey(""); return; }
            Cipher x = Cipher.getInstance("AES/GCM/NoPadding");
            x.init(Cipher.DECRYPT_MODE, key(), new GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP)));
            Api.setInterApiKey(new String(x.doFinal(Base64.decode(encrypted, Base64.NO_WRAP)), "UTF-8"));
        } catch (Exception e) {
            Diag.add("Не удалось расшифровать ключ InterAPI; сохранённый ключ удалён");
            prefs(c).edit().remove("interapi_iv").remove("interapi_key").apply();
            Api.setInterApiKey("");
        }
    }

    static boolean hasInterApiKey(Context c) {
        String encrypted = prefs(c).getString("interapi_key", null);
        String iv = prefs(c).getString("interapi_iv", null);
        return encrypted != null && encrypted.length() > 0 && iv != null && iv.length() > 0;
    }

    static String uid(Context c) {
        return prefs(c).getString("uid", null);
    }

    static void restore(Context c) {
        restoreInterApiKey(c);
        String id = uid(c);
        String deviceId = device(c);
        // В гостевом режиме тоже инициализируем deviceId: иначе getSquareVideos
        // уходит без обязательного поля и API отвечает 40004.
        if (id == null) {
            Api.session(null, null, deviceId);
            return;
        }
        try {
            Cipher x = Cipher.getInstance("AES/GCM/NoPadding");
            x.init(Cipher.DECRYPT_MODE, key(), new GCMParameterSpec(128, Base64.decode(prefs(c).getString("iv", ""), 0)));
            Api.session(id, new String(x.doFinal(Base64.decode(prefs(c).getString("token", ""), 0)), "UTF-8"), deviceId);
        } catch (Exception e) {
            Diag.add("Не удалось расшифровать сессию, нужен повторный вход");
            clear(c);
            Api.session(null, null, deviceId);
        }
    }

    static void clear(Context c) {
        prefs(c).edit().remove("uid").remove("iv").remove("token").apply();
        Api.session(null, null, device(c));
    }
}
