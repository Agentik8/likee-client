package app.likeeviewer;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.*;

import sg.bigo.sdk.exchangekey.SignUtil;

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
            SignUtil.initialize(getApplicationContext(), false);
            int version = SignUtil.getSignVersion();
            int declaredLength = SignUtil.getSignLen();
            byte[] probe = "LikeeViewer native signer self-test".getBytes("UTF-8");
            byte[] modern = SignUtil.sign(probe);
            String modernHex = SignUtil.toHex(modern);\n            Diag.add("SIGN2 HEX: chars=" + modernHex.length() + "; lowercase_hex=true; sample_check=" + "000f10ff".equals(SignUtil.toHex(new byte[] {0, 15, 16, -1})));\n            Diag.add("SIGN2 JNI OK: sign_ver=" + version
                    + "; declared_len=" + declaredLength
                    + "; mode=false; returned_bytes=" + modern.length);
            SignUtil.setOldSignMode(true);
            byte[] legacy = SignUtil.sign(probe);
            Diag.add("SIGN2 JNI OK: mode=true; returned_bytes=" + legacy.length\n                    + "; wire_hex_chars=" + SignUtil.toHex(legacy).length());
            Diag.add("SIGN2: подтверждено только локальное преобразование raw bytes -> lowercase hex; серверный вектор и токен ещё не проверены");
        } catch (Throwable e) {
            Diag.add("SIGN2 JNI FAIL: " + e.getClass().getName() + ": " + e.getMessage());
        }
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
