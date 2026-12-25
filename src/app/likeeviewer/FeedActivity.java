package app.likeeviewer;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.InputType;
import android.graphics.*;
import android.media.MediaPlayer;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.io.InputStream;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

/** Лента на весь экран: свайп вверх — следующее видео, вниз — предыдущее, касание — пауза. */
public class FeedActivity extends Activity implements TextureView.SurfaceTextureListener {
    private final ExecutorService net = Executors.newFixedThreadPool(3);
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final List<Api.Video> items = new ArrayList<Api.Video>();
    private final Set<String> seen = new HashSet<String>();
    private FrameLayout current, neighbor;
    private ImageView cover, nextCover;
    private TextureView texture;
    private TextView info, message;
    private Surface surface;
    private MediaPlayer player;
    private int index, slop;
    private float downY;
    private boolean dragging, animating, loading, paused, resumed;
    private VelocityTracker velocity;
    private final Source source = new Source();
    private String lastError = "";
    private boolean longPressed;
    private String pendingShareUrl;
    private final Runnable longPress = new Runnable() {
        public void run() { longPressed = true; Report.copy(FeedActivity.this, lastError); }
    };

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        slop = ViewConfiguration.get(this).getScaledTouchSlop();
        FrameLayout root = new FrameLayout(this) {
            @Override public boolean onTouchEvent(MotionEvent e) { return touch(e); }
        };
        root.setBackgroundColor(Color.BLACK);
        root.setClickable(true);

        neighbor = new FrameLayout(this);
        nextCover = image();
        neighbor.addView(nextCover, new FrameLayout.LayoutParams(-1, -1));
        neighbor.setVisibility(View.INVISIBLE);
        root.addView(neighbor, new FrameLayout.LayoutParams(-1, -1));

        current = new FrameLayout(this);
        current.setBackgroundColor(Color.BLACK);
        texture = new TextureView(this);
        texture.setSurfaceTextureListener(this);
        current.addView(texture, new FrameLayout.LayoutParams(-1, -1));
        cover = image();
        current.addView(cover, new FrameLayout.LayoutParams(-1, -1));
        info = new TextView(this);
        info.setTextColor(Color.WHITE);
        info.setShadowLayer(4, 1, 1, Color.BLACK);
        int p = (int) (16 * getResources().getDisplayMetrics().density);
        info.setPadding(p, p, p, p);
        info.setMaxLines(6);
        current.addView(info, new FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM));
        root.addView(current, new FrameLayout.LayoutParams(-1, -1));

        message = new TextView(this);
        message.setTextColor(Color.WHITE);
        message.setGravity(Gravity.CENTER);
        message.setPadding(p, p, p, p);
        message.setClickable(true);
        message.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { if (!items.isEmpty() && player == null) promptShareUrl(); }
        });
        root.addView(message, new FrameLayout.LayoutParams(-1, -2, Gravity.CENTER));
        setContentView(root);
        Session.restore(this);
        OriginalSdkBridge.bind();
        // В гостевом режиме задаём ID установки, не затирая восстановленный токен авторизованной сессии.
        if (Session.uid(this) == null) Api.session(null, null, Session.device(this));
        load();
    }

    private ImageView image() {
        ImageView v = new ImageView(this);
        v.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return v;
    }

    private void load() {
        if (loading) return;
        loading = true;
        if (items.isEmpty()) message.setText("Загрузка рекомендаций…");
        Locale l = Locale.getDefault();
        final String country = l.getCountry().length() == 2 ? l.getCountry() : "RU";
        final String language = l.getLanguage();
        final String last = items.isEmpty() ? "" : items.get(items.size() - 1).postId;
        net.execute(new Runnable() {
            public void run() {
                List<Api.Video> page = null;
                String error = null;
                try { page = source.next(country, language, last); }
                catch (Exception e) { error = String.valueOf(e.getMessage()); Diag.add("Лента: " + e); }
                final List<Api.Video> got = page;
                final String err = error;
                ui.post(new Runnable() {
                    public void run() {
                        if (isDestroyed()) return;
                        loading = false;
                        boolean first = items.isEmpty();
                        if (err != null) lastError = err;
                        if (got != null)
                            for (Api.Video v : got)
                                if (Api.playable(v) && seen.add(v.postId)) items.add(v);
                        if (items.isEmpty()) {
                            message.setText((err != null ? "Ошибка: " + err : "Лента пуста.") + "\n\nКоснитесь, чтобы повторить.\nДолгий тап — скопировать отчёт.");
                        } else if (first) {
                            show();
                        } else if (err != null) {
                            Toast.makeText(FeedActivity.this, "Подгрузка не удалась. Долгий тап — скопировать отчёт.", Toast.LENGTH_LONG).show();
                        }
                    }
                });
            }
        });
    }

    private void show() {
        Api.Video v = items.get(index);
        paused = false;
        message.setText("");
        info.setText(v.nickname + "\n" + v.caption + "\n♥ " + v.likes + "   💬 " + v.comments + "   ▶ " + v.views);
        cover.setVisibility(View.VISIBLE);
        picture(cover, v.coverUrl);
        play();
        if (index >= items.size() - 3) load();
    }

    private void picture(final ImageView img, final String url) {
        img.setTag(url);
        img.setImageBitmap(null);
        if (url.length() == 0) return;
        net.execute(new Runnable() {
            public void run() {
                try {
                    URLConnection c = new URL(url).openConnection();
                    c.setConnectTimeout(10000);
                    c.setReadTimeout(10000);
                    InputStream in = c.getInputStream();
                    final Bitmap bm = BitmapFactory.decodeStream(in);
                    in.close();
                    ui.post(new Runnable() { public void run() { if (url.equals(img.getTag())) img.setImageBitmap(bm); } });
                } catch (Exception ignored) { }
            }
        });
    }

    private void release() {
        if (player != null) { player.release(); player = null; }
    }

    private void play() {
        release();
        if (surface == null || items.isEmpty() || !resumed) return;
        final Api.Video video = items.get(index);
        if (video.videoUrl.length() == 0) {
            if (video.profileUid != null && video.profileUid.matches("\\d+")
                    && video.postId != null && video.postId.matches("\\d+")) {
                message.setText("Получение серверного MP4 через оригинальный Likee RPC…");
                Diag.add("Feed playback: trying original profile RPC for post " + video.postId
                        + ", profileUid=" + video.profileUid);
                OriginalSdkBridge.resolveProfileVideo(video.profileUid, video.postId,
                        new OriginalSdkBridge.VideoResult() {
                    @Override public void onResult(String url, String rpcError) {
                        if (isDestroyed() || items.isEmpty() || items.get(index) != video) return;
                        if (url != null && url.length() > 0) {
                            video.videoUrl = url;
                            message.setText("");
                            Diag.add("Feed playback: original RPC supplied server MP4");
                            play();
                            return;
                        }
                        Diag.add("Feed playback: original RPC did not return MP4: " + rpcError);
                        resolveFeedFallback(video, rpcError);
                    }
                });
            } else {
                Diag.add("Feed playback: profile UID missing; cannot call original profile RPC");
                resolveFeedFallback(video, "profile UID missing for this feed item");
            }
            return;
        }
        final MediaPlayer p = new MediaPlayer();
        player = p;
        try {
            p.setDataSource(video.videoUrl);
            p.setSurface(surface);
            p.setLooping(true);
            p.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                public void onPrepared(MediaPlayer m) { if (m == player && !paused) m.start(); }
            });
            p.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() {
                public void onVideoSizeChanged(MediaPlayer m, int w, int h) { if (m == player) fit(w, h); }
            });
            p.setOnInfoListener(new MediaPlayer.OnInfoListener() {
                public boolean onInfo(MediaPlayer m, int what, int extra) {
                    if (m == player && what == MediaPlayer.MEDIA_INFO_VIDEO_RENDERING_START) cover.setVisibility(View.INVISIBLE);
                    return false;
                }
            });
            p.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                public boolean onError(MediaPlayer m, int what, int extra) {
                    if (m == player) broken("Плеер не смог открыть видео, код " + what + "/" + extra);
                    return true;
                }
            });
            p.prepareAsync();
        } catch (Exception e) {
            broken("Плеер: " + e);
        }
    }

    private void resolveFeedFallback(final Api.Video video, final String rpcError) {
        message.setText("Оригинальный RPC не вернул MP4; проверяю резервные серверные источники…");
        net.execute(new Runnable() {
            public void run() {
                String error = null;
                try { Api.resolve(video); }
                catch (Exception e) { error = String.valueOf(e.getMessage()); }
                final String err = error;
                ui.post(new Runnable() {
                    public void run() {
                        if (isDestroyed() || items.isEmpty() || items.get(index) != video) return;
                        if (err == null && video.videoUrl != null && video.videoUrl.length() > 0) {
                            message.setText("");
                            play();
                        } else {
                            broken((rpcError == null ? "" : rpcError + "\\n") + (err == null ? "Server did not return an MP4 URL" : err));
                        }
                    }
                });
            }
        });
    }

    private void broken(String error) {
        release();
        lastError = error;
        Diag.add(error);
        message.setText(error + "\nЛистайте дальше. Долгий тап — скопировать отчёт.");
    }

    /** Ручной резерв: профильная лента не содержит Share URL, поэтому пользователь может передать ссылку конкретного ролика. */
    private void promptShareUrl() {
        final EditText link = new EditText(this);
        link.setSingleLine(true);
        link.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        link.setHint("https://l.likee.video/v/...");
        new AlertDialog.Builder(this)
                .setTitle("Открыть ролик по Share-ссылке")
                .setMessage("Вставьте ссылку, скопированную в Likee через «Поделиться» → «Копировать ссылку».")
                .setView(link)
                .setPositiveButton("Найти MP4", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        final String value = link.getText().toString().trim();
                        if (value.length() == 0) { broken("Share-ссылка не введена"); return; }
                        pendingShareUrl = value;
                        message.setText("Ищу прямой MP4 по Share-ссылке…");
                        net.execute(new Runnable() {
                            public void run() {
                                try {
                                    final String url = Api.resolveInputUrl(value);
                                    ui.post(new Runnable() { public void run() {
                                        if (isDestroyed()) return;
                                        Api.Video v = items.get(index);
                                        v.videoUrl = url;
                                        message.setText("");
                                        play();
                                    }});
                                } catch (final Exception e) {
                                    ui.post(new Runnable() { public void run() {
                                        if (!isDestroyed()) promptApify(e.getMessage());
                                    }});
                                }
                            }
                        });
                    }
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void promptApify(final String directError) {
        final EditText token = new EditText(this);
        token.setSingleLine(true);
        token.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        token.setHint("Apify API token");
        new AlertDialog.Builder(this)
                .setTitle("Резервный поиск MP4")
                .setMessage("Прямая ссылка не раскрыла MP4. Можно проверить Share-ссылку через Apify. Запрос может тарифицироваться. Токен используется только для этого запроса и не сохраняется.")
                .setView(token)
                .setPositiveButton("Проверить", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        final String secret = token.getText().toString().trim();
                        if (secret.length() == 0) { broken("Apify token не введён"); return; }
                        net.execute(new Runnable() {
                            public void run() {
                                try {
                                    final String url = Api.resolveShareUrlWithApify(pendingShareUrl, secret);
                                    ui.post(new Runnable() { public void run() {
                                        if (isDestroyed()) return;
                                        items.get(index).videoUrl = url;
                                        message.setText("");
                                        play();
                                    }});
                                } catch (final Exception e) {
                                    ui.post(new Runnable() { public void run() { if (!isDestroyed()) broken(e.getMessage()); }});
                                }
                            }
                        });
                    }
                })
                .setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) { broken(directError); }
                })
                .show();
    }

    /** Вписываем видео в экран с сохранением пропорций. */
    private void fit(int w, int h) {
        float vw = texture.getWidth(), vh = texture.getHeight();
        if (w <= 0 || h <= 0 || vw <= 0 || vh <= 0) return;
        float k = Math.min(vw / w, vh / h);
        Matrix m = new Matrix();
        m.setScale(w * k / vw, h * k / vh, vw / 2, vh / 2);
        texture.setTransform(m);
    }

    private boolean touch(MotionEvent e) {
        if (animating) return true;
        float dy = e.getRawY() - downY;
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                downY = e.getRawY();
                dragging = false;
                velocity = VelocityTracker.obtain();
                velocity.addMovement(e);
                longPressed = false;
                ui.postDelayed(longPress, ViewConfiguration.getLongPressTimeout());
                break;
            case MotionEvent.ACTION_MOVE:
                if (velocity == null) break;
                velocity.addMovement(e);
                if (!dragging && !longPressed && Math.abs(dy) > slop) { dragging = true; ui.removeCallbacks(longPress); }
                if (dragging && !items.isEmpty()) drag(dy);
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                ui.removeCallbacks(longPress);
                if (velocity == null) break;
                velocity.addMovement(e);
                velocity.computeCurrentVelocity(1000);
                float speed = velocity.getYVelocity();
                velocity.recycle();
                velocity = null;
                if (dragging) { if (!items.isEmpty()) settle(dy, speed, e.getActionMasked() == MotionEvent.ACTION_UP); }
                else if (!longPressed && e.getActionMasked() == MotionEvent.ACTION_UP) tap();
                break;
        }
        return true;
    }

    private void tap() {
        if (items.isEmpty()) { load(); return; }
        if (player == null) return;
        paused = !paused;
        try {
            if (paused) player.pause(); else player.start();
        } catch (IllegalStateException ignored) { }
    }

    private void drag(float dy) {
        int target = index + (dy < 0 ? 1 : -1);
        boolean has = target >= 0 && target < items.size();
        current.setTranslationY(has ? dy : dy / 4);
        if (!has) { neighbor.setVisibility(View.INVISIBLE); if (dy < 0) load(); return; }
        String url = items.get(target).coverUrl;
        if (!url.equals(nextCover.getTag())) picture(nextCover, url);
        neighbor.setTranslationY(dy + (dy < 0 ? current.getHeight() : -current.getHeight()));
        neighbor.setVisibility(View.VISIBLE);
    }

    private void settle(float dy, float speed, boolean released) {
        final int target = index + (dy < 0 ? 1 : -1);
        int h = current.getHeight();
        final boolean go = released && target >= 0 && target < items.size()
                && (Math.abs(dy) > h / 5 || (Math.abs(speed) > 1000 && Math.signum(speed) == Math.signum(dy)));
        animating = true;
        float end = go ? (dy < 0 ? -h : h) : 0;
        if (neighbor.getVisibility() == View.VISIBLE)
            neighbor.animate().translationY(go ? 0 : (dy < 0 ? h : -h)).setDuration(200);
        current.animate().translationY(end).setDuration(200).withEndAction(new Runnable() {
            public void run() {
                if (go) {
                    release();
                    index = target;
                    // Пока грузится новое видео, поверх старого кадра стоит его обложка.
                    show();
                }
                current.setTranslationY(0);
                neighbor.setVisibility(View.INVISIBLE);
                animating = false;
            }
        });
    }

    @Override protected void onResume() { super.onResume(); resumed = true; if (!items.isEmpty()) show(); }
    @Override protected void onPause() { resumed = false; ui.removeCallbacks(longPress); release(); super.onPause(); }

    @Override protected void onDestroy() {
        release();
        net.shutdownNow();
        super.onDestroy();
    }

    public void onSurfaceTextureAvailable(SurfaceTexture t, int w, int h) { surface = new Surface(t); play(); }
    public void onSurfaceTextureSizeChanged(SurfaceTexture t, int w, int h) { }
    public void onSurfaceTextureUpdated(SurfaceTexture t) { }
    public boolean onSurfaceTextureDestroyed(SurfaceTexture t) {
        release();
        if (surface != null) surface.release();
        surface = null;
        return true;
    }
}
