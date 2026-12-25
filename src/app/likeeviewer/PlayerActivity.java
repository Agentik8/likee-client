package app.likeeviewer;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.net.URLEncoder;

public class PlayerActivity extends Activity {
    private String shareUrl;
    private String externalUrl;
    private String videoUrl;
    private TextView status;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        OriginalSdkBridge.bind();
        videoUrl = clean(getIntent().getStringExtra("url"));
        String author = clean(getIntent().getStringExtra("likeeId"));
        String postId = clean(getIntent().getStringExtra("postId"));
        String profileUid = clean(getIntent().getStringExtra("profileUid"));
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
        if (profileUid.matches("\\d+") && postId.matches("\\d+")) {
            resolveOriginal(profileUid, postId);
        } else {
            showProfileFallback("Для публикации не передан числовой UID автора.");
        }
    }

    private static String clean(String s) { return s == null ? "" : s.trim(); }

    private String buildVideoPage(String author, String postId) {
        if (author.length() == 0 || !postId.matches("\\d+")) return "https://likee.video/";
        try {
            return "https://likee.video/@" + URLEncoder.encode(author.replaceFirst("^@", ""), "UTF-8")
                    + "/video/" + postId;
        } catch (Exception e) { return "https://likee.video/"; }
    }

    private void resolveOriginal(String uid, String postId) {
        LinearLayout root = new LinearLayout(this);
        root.setGravity(Gravity.CENTER);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF000000);
        status = new TextView(this);
        status.setTextColor(0xFFFFFFFF);
        status.setText("Получение серверного MP4 через оригинальный Likee RPC…");
        root.addView(status);
        setContentView(root);
        OriginalSdkBridge.resolveProfileVideo(uid, postId, new OriginalSdkBridge.VideoResult() {
            @Override public void onResult(final String url, final String error) {
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        if (isFinishing() || isDestroyed()) return;
                        if (url != null && url.length() > 0) {
                            videoUrl = url;
                            Diag.add("Playback: original RPC supplied server MP4");
                            play(url);
                        } else {
                            Diag.add("Original profile RPC did not return MP4: " + error);
                            showProfileFallback(error);
                        }
                    }
                });
            }
        });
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
        view.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            public void onPrepared(MediaPlayer p) { p.setLooping(true); }
        });
        view.setOnErrorListener(new MediaPlayer.OnErrorListener() {
            public boolean onError(MediaPlayer p, int what, int extra) {
                showExternalDialog("Встроенный плеер не смог открыть серверное видео (" + what + "/" + extra + ").");
                return true;
            }
        });
        view.setVideoURI(Uri.parse(url));
        view.start();
    }

    private void showProfileFallback(String reason) {
        String detail = reason == null || reason.length() == 0 ? "" : "\\n\\nПричина: " + reason;
        new AlertDialog.Builder(this)
                .setTitle("Не удалось получить серверный MP4")
                .setMessage("Оригинальный профильный RPC не вернул прямую ссылку. Можно открыть ролик во внешнем приложении или вставить настоящую Share-ссылку." + detail)
                .setPositiveButton("Открыть в приложении / браузере", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { openExternal(externalUrl); }
                })
                .setNeutralButton("Вставить Share-ссылку", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { askShareUrl(); }
                })
                .setNegativeButton("Закрыть", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { finish(); }
                })
                .setOnCancelListener(new DialogInterface.OnCancelListener() {
                    public void onCancel(DialogInterface d) { finish(); }
                })
                .show();
    }

    private void showShareActions() {
        new AlertDialog.Builder(this)
                .setTitle("Share-ссылка Likee")
                .setMessage("Можно передать ссылку приложению Likee или браузеру, либо попробовать получить серверный MP4 во встроенном плеере.")
                .setPositiveButton("Открыть внешне", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { openExternal(shareUrl); }
                })
                .setNeutralButton("Попробовать внутри", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { resolveShare(); }
                })
                .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { finish(); }
                })
                .setOnCancelListener(new DialogInterface.OnCancelListener() {
                    public void onCancel(DialogInterface d) { finish(); }
                })
                .show();
    }

    private void askShareUrl() {
        final EditText field = new EditText(this);
        field.setSingleLine(true);
        field.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        field.setHint("https://l.likee.video/v/...");
        new AlertDialog.Builder(this)
                .setTitle("Вставьте Share-ссылку")
                .setMessage("В Likee нажмите «Поделиться» → «Копировать ссылку».")
                .setView(field)
                .setPositiveButton("Продолжить", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) {
                        String value = field.getText().toString().trim();
                        if (!value.matches("(?i)^https://(www\\.)?(l\\.)?likee\\.video/.*")) {
                            showExternalDialog("Нужна настоящая HTTPS Share-ссылка Likee.");
                            return;
                        }
                        shareUrl = value;
                        externalUrl = value;
                        showShareActions();
                    }
                })
                .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { finish(); }
                })
                .show();
    }

    private void resolveShare() {
        final String link = shareUrl;
        Toast.makeText(this, "Проверяю Share-страницу…", Toast.LENGTH_SHORT).show();
        new Thread(new Runnable() {
            public void run() {
                try {
                    final String resolved = Api.resolveShareUrl(link);
                    runOnUiThread(new Runnable() {
                        public void run() { play(resolved); }
                    });
                } catch (final Exception e) {
                    runOnUiThread(new Runnable() {
                        public void run() { showExternalDialog("Прямая MP4-ссылка не найдена. " + safeMessage(e)); }
                    });
                }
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
                .setPositiveButton("Открыть", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) {
                        openExternal(externalUrl != null && externalUrl.length() > 0 ? externalUrl : shareUrl);
                    }
                })
                .setNegativeButton("Закрыть", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int w) { finish(); }
                })
                .show();
    }

    private void openExternal(String url) {
        if (url == null || url.length() == 0) { finish(); return; }
        try {
            Intent view = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(Intent.createChooser(view, "Открыть видео Likee"));
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Не найдено приложение для открытия ссылки.", Toast.LENGTH_LONG).show();
        }
    }
}
