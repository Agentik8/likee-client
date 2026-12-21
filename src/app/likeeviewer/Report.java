package app.likeeviewer;

import android.content.*;
import android.os.Build;
import android.widget.Toast;
import java.util.Locale;

class Report {
    static String build(String error) {
        return "Likee Viewer 0.4, Android " + Build.VERSION.RELEASE + ", " + Build.MANUFACTURER + " " + Build.MODEL
                + ", " + Locale.getDefault() + "\n" + (error.length() > 0 ? "Ошибка: " + error + "\n" : "") + "\n" + Diag.text();
    }

    static void copy(Context c, String error) {
        ((ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE))
                .setPrimaryClip(ClipData.newPlainText("Likee Viewer", build(error)));
        Toast.makeText(c, "Отчёт скопирован", Toast.LENGTH_SHORT).show();
    }
}
