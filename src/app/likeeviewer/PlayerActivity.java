package app.likeeviewer;

import android.app.Activity;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class PlayerActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        final Api.Video video = new Api.Video();
        video.videoUrl = String.valueOf(getIntent().getStringExtra("url"));
        video.likeeId = String.valueOf(getIntent().getStringExtra("likeeId"));
        video.postId = String.valueOf(getIntent().getStringExtra("postId"));
        final String shareUrl = getIntent().getStringExtra("shareUrl");
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF000000);
        final VideoView v = new VideoView(this);
        root.addView(v, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
        setContentView(root);
        MediaController mc = new MediaController(this);
        mc.setAnchorView(v);
        v.setMediaController(mc);
        v.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            public void onPrepared(MediaPlayer p) { p.setLooping(true); }
        });
        v.setOnErrorListener(new MediaPlayer.OnErrorListener() {
            public boolean onError(MediaPlayer p, int what, int extra) {
                fail("Плеер не смог открыть видео, код " + what + "/" + extra);
                return true;
            }
        });
        new Thread() {
            public void run() {
                try {
                    final String url = shareUrl != null ? Api.resolveInputUrl(shareUrl) : Api.resolve(video);
                    runOnUiThread(new Runnable() {
                        public void run() { if (!isDestroyed()) { v.setVideoURI(Uri.parse(url)); v.start(); } }
                    });
                } catch (final Exception e) {
                    runOnUiThread(new Runnable() { public void run() { if (!isDestroyed()) fail(e.getMessage()); } });
                }
            }
        }.start();
    }

    private void fail(final String error) {
        Diag.add(error);
        TextView t = new TextView(this);
        t.setTextColor(0xFFFFFFFF);
        t.setBackgroundColor(0xFF000000);
        t.setGravity(Gravity.CENTER);
        t.setText(error + "\n\nДолгий тап — скопировать отчёт");
        t.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View x) { Report.copy(PlayerActivity.this, error); return true; }
        });
        setContentView(t);
    }
}
