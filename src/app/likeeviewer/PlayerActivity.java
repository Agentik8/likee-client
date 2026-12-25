package app.likeeviewer;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.net.URLEncoder;

public class PlayerActivity extends Activity {
    private String shareUrl;
    private String externalUrl;
    private String videoUrl;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        videoUrl = clean(getIntent().getStringExtra("url"));
        String author = clean(getIntent().getStringExtra("likeeId"));
        String postId = clean(getIntent().getStringExtra("postId"));
        shareUrl = clean(getIntent().getStringExtra("shareUrl"));
        if (shareUrl.length() > 0) {
            externalUrl = shareUrl;
            showShareActions();
            return;
        }
        if (videoUrl.length() > 0) {
            play(videoUrl);
            return;
        }
        externalUrl = buildVideoPage(author, postId);
        showProfileFallback();
    }

    private static String clean(String s) { return s == null ? "" : s.trim(); }

    private String buildVideoPage(String author, String postId) {
        if (author.length() == 0 || !postId.matches("\\d+")) return "https://likee.video/";
        try {
            return "https://likee.video/@" + URLEncoder.encode(author.replaceFirst("^@", ""), "UTF-8")
                    + "/video/" + postId;
        } catch (Exception e) { return "https://likee.video/"; }
    }

    private void play(String url) {
        final VideoView view = new VideoView(this);
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF000000);
        root.addView(view, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
        setContentView(root);
        MediaController controller = new MediaController(this);
        controller.setAnchorView(view);
        view.setMediaController(controller);
        view.setOnPreparedListener(p -> p.setLooping(true));
        view.setOnErrorListener((p, what, extra) -> {
            showExternalDialog("Встроенный плеер не смог открыть серверное видео (" + what + "/" + extra + ").");
            return true;
        });
        view.setVideoURI(Uri.parse(url));
        view.start();
    }

    private void showProfileFallback() {
        new AlertDialog.Builder(this)
                .setTitle("Видео недоступно во встроенном плеере")
                .setMessage("Likee отдаёт сведения о ролике, но не предоставляет прямой MP4. Повторные запросы к API не выполняются. Можно открыть ролик через установленное приложение Likee или браузер. Для попытки встроенного воспроизведения вставьте настоящую Share-ссылку.")
                .setPositiveButton("Открыть в приложении / браузере", (d, w) -> openExternal(externalUrl))
                .setNeutralButton("Вставить Share-ссылку", (d, w) -> askShareUrl())
                .setNegativeButton("Закрыть", (d, w) -> finish())
                .setOnCancelListener(d -> finish())
                .show();
    }

    private void showShareActions() {
        new AlertDialog.Builder(this)
                .setTitle("Share-ссылка Likee")
                .setMessage("Можно сразу передать ссылку приложению Likee или браузеру. Либо явно запустить попытку извлечения серверного MP4 во встроенный плеер.")
                .setPositiveButton("Открыть внешне", (d, w) -> openExternal(shareUrl))
                .setNeutralButton("Попробовать внутри", (d, w) -> resolveShare())
                .setNegativeButton("Отмена", (d, w) -> finish())
                .setOnCancelListener(d -> finish())
                .show();
    }

    private void askShareUrl() {
        final EditText field = new EditText(this);
        field.setSingleLine(true);
        field.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_URI);
        field.setHint("https://l.likee.video/v/...");
        new AlertDialog.Builder(this)
                .setTitle("Вставьте Share-ссылку")
                .setMessage("В Likee нажмите «Поделиться» → «Копировать ссылку».")
                .setView(field)
                .setPositiveButton("Продолжить", (d, w) -> {
                    String value = field.getText().toString().trim();
                    if (!value.matches("(?i)^https://(www\\.)?(l\\.)?likee\\.video/.*")) {
                        showExternalDialog("Нужна настоящая HTTPS Share-ссылка Likee.");
                        return;
                    }
                    shareUrl = value;
                    showShareActions();
                })
                .setNegativeButton("Отмена", (d, w) -> finish())
                .show();
    }

    private void resolveShare() {
        final String link = shareUrl;
        Toast.makeText(this, "Проверяю Share-страницу…", Toast.LENGTH_SHORT).show();
        new Thread(() -> {
            try {
                final String resolved = Api.resolveShareUrl(link);
                runOnUiThread(() -> play(resolved));
            } catch (final Exception e) {
                runOnUiThread(() -> showExternalDialog("Прямая MP4-ссылка не найдена. " + safeMessage(e)));
            }
        }).start();
    }

    private String safeMessage(Exception e) {
        String m = e == null ? "" : e.getMessage();
        return m == null ? "Ошибка получения видео." : m;
    }

    private void showExternalDialog(String message) {
        if (isFinishing() || isDestroyed()) return;
        new AlertDialog.Builder(this)
                .setTitle("Открыть видео внешне")
                .setMessage(message + "\\n\\nПередать ссылку системному приложению?")
                .setPositiveButton("Открыть", (d, w) -> openExternal(externalUrl != null && externalUrl.length() > 0 ? externalUrl : shareUrl))
                .setNegativeButton("Закрыть", (d, w) -> finish())
                .show();
    }

    private void openExternal(String url) {
        if (url == null || url.length() == 0) {
            finish();
            return;
        }
        try {
            Intent view = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(Intent.createChooser(view, "Открыть видео Likee"));
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Не найдено приложение для открытия ссылки.", Toast.LENGTH_LONG).show();
        }
    }
}
