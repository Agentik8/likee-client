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
        OriginalSdkBridge.bind();
        Session.restore(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        final Button check = new Button(this);
        check.setText("Проверить связь с Likee");
        root.addView(check);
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

    }

    private void show() {
        log.setText("Долгий тап по тексту — скопировать всё.\n\n" + Diag.text());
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
