package app.likeeviewer;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class PlayerActivity extends Activity {
    private VideoView videoView;
    private String shareUrl;
    private boolean apifyPromptShown;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Api.Video video = new Api.Video();
        video.videoUrl = emptyIfNull(getIntent().getStringExtra("url"));
        video.likeeId = emptyIfNull(getIntent().getStringExtra("likeeId"));
        video.postId = emptyIfNull(getIntent().getStringExtra("postId"));
        shareUrl = getIntent().getStringExtra("shareUrl");
        if (shareUrl != null && shareUrl.trim().length() == 0) shareUrl = null;
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF000000);
        videoView = new VideoView(this);
        root.addView(videoView, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
        setContentView(root);
        MediaController mc = new MediaController(this);
        mc.setAnchorView(videoView);
        videoView.setMediaController(mc);
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            public void onPrepared(MediaPlayer p) { p.setLooping(true); }
        });
        videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() {
            public boolean onError(MediaPlayer p, int what, int extra) {
                fail("Плеер не смог открыть видео, код " + what + "/" + extra);
                return true;
            }
        });
        resolve(video);
    }

    private static String emptyIfNull(String value) {
        return value == null ? "" : value;
    }

    private void resolve(final Api.Video video) {
        new Thread() {
            public void run() {
                try {
                    final String url = shareUrl != null ? Api.resolveInputUrl(shareUrl) : Api.resolve(video);
                    runOnUiThread(new Runnable() {
                        public void run() { startPlayback(url); }
                    });
                } catch (final Exception e) {
                    runOnUiThread(new Runnable() {
                        public void run() {
                            if (!apifyPromptShown && !isDestroyed()) promptShareUrl(e.getMessage());
                            else fail(e.getMessage());
                        }
                    });
                }
            }
        }.start();
    }


    private void promptShareUrl(String previousError) {
        final EditText link = new EditText(this);
        link.setSingleLine(true);
        link.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        link.setHint("https://l.likee.video/v/...");
        new AlertDialog.Builder(this)
                .setTitle("Нужна Share-ссылка Likee")
                .setMessage("В данных профиля нет прямого MP4 и отсутствует Share-ссылка. Откройте ролик в Likee, нажмите «Поделиться» → «Копировать ссылку» и вставьте её сюда.\n\n" + (previousError == null ? "" : previousError))
                .setView(link)
                .setPositiveButton("Продолжить", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        String value = link.getText().toString().trim();
                        if (value.length() == 0) { fail("Share-ссылка не введена."); return; }
                        shareUrl = value;
                        new Thread() {
                            public void run() {
                                try {
                                    final String url = Api.resolveInputUrl(shareUrl);
                                    runOnUiThread(new Runnable() {
                                        public void run() { startPlayback(url); }
                                    });
                                } catch (final Exception e) {
                                    runOnUiThread(new Runnable() {
                                        public void run() { if (!isDestroyed()) promptApify(e.getMessage()); }
                                    });
                                }
                            }
                        }.start();
                    }
                })
                .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) { fail(previousError); }
                })
                .show();
    }

    private void promptApify(String directError) {
        apifyPromptShown = true;
        final EditText token = new EditText(this);
        token.setSingleLine(true);
        token.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        token.setHint("Apify API token");
        new AlertDialog.Builder(this)
                .setTitle("Резервное получение MP4")
                .setMessage("Прямая Share-ссылка не раскрыла MP4. Можно проверить её через Apify Actor. Нужен ваш Apify API token; он используется только для этого запроса, не сохраняется и не записывается в журнал. Запрос может тарифицироваться Apify.")
                .setView(token)
                .setPositiveButton("Проверить через Apify", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        final String secret = token.getText().toString().trim();
                        if (secret.length() == 0) { fail("Apify token не введён."); return; }
                        new Thread() {
                            public void run() {
                                try {
                                    final String url = Api.resolveShareUrlWithApify(shareUrl, secret);
                                    runOnUiThread(new Runnable() {
                                        public void run() { startPlayback(url); }
                                    });
                                } catch (final Exception e) {
                                    runOnUiThread(new Runnable() {
                                        public void run() { if (!isDestroyed()) fail(e.getMessage()); }
                                    });
                                }
                            }
                        }.start();
                    }
                })
                .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        fail(directError == null ? "Не удалось получить прямую ссылку." : directError);
                    }
                })
                .show();
    }

    private void startPlayback(String url) {
        if (isDestroyed()) return;
        videoView.setVideoURI(Uri.parse(url));
        videoView.start();
    }

    private void fail(final String error) {
        Diag.add(error);
        TextView t = new TextView(this);
        t.setTextColor(0xFFFFFFFF);
        t.setBackgroundColor(0xFF000000);
        t.setGravity(Gravity.CENTER);
        t.setPadding(24, 24, 24, 24);
        t.setText(error + "\n\nДолгий тап — скопировать отчёт");
        t.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View x) { Report.copy(PlayerActivity.this, error); return true; }
        });
        setContentView(t);
    }
}
