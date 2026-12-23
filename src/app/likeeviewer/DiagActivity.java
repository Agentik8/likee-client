package app.likeeviewer;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.*;

public class DiagActivity extends Activity {
    private TextView log;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle("Диагностика");
        Session.restore(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        final Button check = new Button(this);
        check.setText("Проверить связь с Likee");
        root.addView(check);
        final Button signer = new Button(this);
        signer.setText("Проверить оригинальный механизм подписи");
        root.addView(signer);
        log = new TextView(this);
        log.setPadding(16, 16, 16, 16);
        log.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View v) { Report.copy(DiagActivity.this, ""); return true; }
        });
        ScrollView s = new ScrollView(this);
        s.addView(log);
        root.addView(s);
        setContentView(root);
        show();
        check.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                check.setEnabled(false);
                log.setText("Проверяю, это может занять минуту…");
                new Thread() {
                    public void run() {
                        test();
                        runOnUiThread(new Runnable() { public void run() { check.setEnabled(true); show(); } });
                    }
                }.start();
            }
        });
        signer.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                signer.setEnabled(false);
                log.setText("Проверяю загрузку оригинальной native-библиотеки…");
                new Thread(new Runnable() {
                    public void run() {
                        testSigner();
                        runOnUiThread(new Runnable() {
                            public void run() { signer.setEnabled(true); show(); }
                        });
                    }
                }).start();
            }
        });
    }

    private void show() {
        log.setText("Долгий тап по тексту — скопировать всё.\n\n" + Diag.text());
    }

    private void testSigner() {
        Diag.add("=== ОРИГИНАЛЬНЫЙ SIGN2: проверка JNI");
        try {
            Class<?> type = Class.forName("sg.bigo.sdk.exchangekey.SignUtil");
            java.lang.reflect.Method sign2 = type.getMethod("sign2", byte[].class);
            int version = -1;
            int declaredLength = -1;
            try { version = ((Integer) type.getMethod("getSignVersion").invoke(null)).intValue(); } catch (Throwable ignored) { }
            try { declaredLength = ((Integer) type.getMethod("getSignLen").invoke(null)).intValue(); } catch (Throwable ignored) { }
            byte[] probe = "LikeeViewer native signer self-test".getBytes("UTF-8");
            byte[] raw = (byte[]) sign2.invoke(null, new Object[] { probe });
            if (raw == null || raw.length == 0) throw new IllegalStateException("sign2 returned empty bytes");
            String hex = toHex(raw);
            Diag.add("SIGN2 JNI OK: sign_ver=" + version
                    + "; declared_len=" + declaredLength
                    + "; returned_bytes=" + raw.length
                    + "; wire_hex_chars=" + hex.length()
                    + "; lowercase_hex=true"
                    + "; sample_check=" + "000f10ff".equals(toHex(new byte[] {0, 15, 16, -1})));
            Diag.add("SIGN2: проверен только локальный вызов оригинального signer и hex-кодирование; серверный вектор и токен не проверены");
        } catch (Throwable e) {
            Throwable cause = e;
            if (e instanceof java.lang.reflect.InvocationTargetException && ((java.lang.reflect.InvocationTargetException)e).getCause() != null) {
                cause = ((java.lang.reflect.InvocationTargetException)e).getCause();
            }
            Diag.add("SIGN2 JNI FAIL: " + cause.getClass().getName() + ": " + cause.getMessage());
        }
    }

    private static String toHex(byte[] bytes) {
        StringBuilder out = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) {
            int b = value & 0xff;
            if (b < 16) out.append('0');
            out.append(Integer.toHexString(b));
        }
        return out.toString();
    }

    private void test() {
        String country = Locale.getDefault().getCountry();
        if (country.length() != 2) country = "RU";
        Diag.add("=== ПРОВЕРКА, страна " + country);
        try {
            int n = Api.recommended(country, Locale.getDefault().getLanguage(), "").size();
            Diag.add("ИТОГ общая лента: видео " + n);
        } catch (Exception e) { Diag.add("ИТОГ общая лента: " + e.getMessage()); }
        List<String> authors = new ArrayList<String>();
        try {
            authors = Api.producers(country);
            Diag.add("ИТОГ популярные авторы: " + authors.size());
        } catch (Exception e) { Diag.add("ИТОГ популярные авторы: " + e.getMessage()); }
        if (authors.isEmpty()) return;
        try {
            List<Api.Video> l = Api.videos(authors.get(0), "");
            Diag.add("ИТОГ видео автора: " + l.size());
            if (l.isEmpty()) return;
            Api.resolve(l.get(0));
            Diag.add("ИТОГ ссылка на видеофайл получена");
        } catch (Exception e) { Diag.add("ИТОГ видео автора: " + e.getMessage()); }
    }
}
