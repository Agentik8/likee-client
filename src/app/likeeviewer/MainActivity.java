package app.likeeviewer;

import android.app.Activity;
import android.content.Intent;
import android.graphics.*;
import android.os.*;
import android.util.LruCache;
import android.view.*;
import android.view.inputmethod.*;
import android.webkit.*;
import android.widget.*;
import java.io.InputStream;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class MainActivity extends Activity {
    private final ExecutorService net = Executors.newFixedThreadPool(4);
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final List<Api.Video> items = new ArrayList<Api.Video>();
    private final LruCache<String, Bitmap> covers = new LruCache<String, Bitmap>(80);
    private EditText input;
    private TextView status;
    private Button more;
    private BaseAdapter adapter;
    private WebView web;
    private String uid;
    private int generation;
    private boolean loading;

    private int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density); }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(8), dp(8), dp(8), dp(8));

        LinearLayout bar = new LinearLayout(this);
        input = new EditText(this);
        input.setHint("@имя автора или числовой uid");
        input.setSingleLine(true);
        input.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
        input.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView v, int a, KeyEvent e) { search(); return true; }
        });
        bar.addView(input, new LinearLayout.LayoutParams(0, -2, 1));
        Button go = new Button(this);
        go.setText("Найти");
        go.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { search(); } });
        bar.addView(go);
        root.addView(bar);

        Button feed = new Button(this);
        feed.setText("▶ Рекомендации");
        feed.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivity(new Intent(MainActivity.this, FeedActivity.class)); }
        });
        root.addView(feed);

        Button account = new Button(this);
        account.setText("Мой аккаунт");
        account.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivity(new Intent(MainActivity.this, AccountActivity.class)); }
        });
        root.addView(account);

        Button diag = new Button(this);
        diag.setText("Диагностика");
        diag.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivity(new Intent(MainActivity.this, DiagActivity.class)); }
        });
        root.addView(diag);

        status = new TextView(this);
        status.setText("Неофициальный просмотр публичных видео Likee. Введите имя автора.");
        status.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View v) { Report.copy(MainActivity.this, status.getText().toString()); return true; }
        });
        root.addView(status);

        ListView list = new ListView(this);
        more = new Button(this);
        more.setText("Загрузить ещё");
        more.setVisibility(View.GONE);
        more.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { load(); } });
        list.addFooterView(more);
        adapter = new BaseAdapter() {
            public int getCount() { return items.size(); }
            public Object getItem(int i) { return items.get(i); }
            public long getItemId(int i) { return i; }
            public View getView(int i, View old, ViewGroup p) { return row(i, old); }
        };
        list.setAdapter(adapter);
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> a, View v, int i, long id) {
                if (i < items.size()) startActivity(new Intent(MainActivity.this, PlayerActivity.class)
                        .putExtra("url", items.get(i).videoUrl).putExtra("likeeId", items.get(i).likeeId)
                        .putExtra("postId", items.get(i).postId)
                        .putExtra("profileUid", uid));
            }
        });
        list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            public boolean onItemLongClick(AdapterView<?> a, View v, final int i, long id) {
                if (i >= items.size()) return true;
                new android.app.AlertDialog.Builder(MainActivity.this)
                        .setTitle("Видео Likee")
                        .setItems(new String[] {"Воспроизвести", "Получить ссылку"}, new android.content.DialogInterface.OnClickListener() {
                            public void onClick(android.content.DialogInterface dialog, int which) {
                                Api.Video item = items.get(i);
                                Intent action = new Intent(MainActivity.this, PlayerActivity.class)
                                        .putExtra("url", item.videoUrl)
                                        .putExtra("likeeId", item.likeeId)
                                        .putExtra("postId", item.postId)
                                        .putExtra("profileUid", uid);
                                if (which == 1) action.putExtra("resolveOnly", true);
                                startActivity(action);
                            }
                        }).show();
                return true;
            }
        });
        root.addView(list, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
        Session.restore(this);
        OriginalSdkBridge.bind();
        String mine = getIntent().getStringExtra("uid");
        if (mine != null && mine.matches("\\d+")) { input.setText(mine); search(); }
    }

    private View row(int i, View old) {
        LinearLayout r = (LinearLayout) old;
        if (r == null) {
            r = new LinearLayout(this);
            r.setPadding(0, dp(6), 0, dp(6));
            ImageView img = new ImageView(this);
            img.setScaleType(ImageView.ScaleType.CENTER_CROP);
            r.addView(img, new LinearLayout.LayoutParams(dp(90), dp(130)));
            TextView t = new TextView(this);
            t.setPadding(dp(10), 0, 0, 0);
            r.addView(t, new LinearLayout.LayoutParams(0, -2, 1));
        }
        Api.Video v = items.get(i);
        ((TextView) r.getChildAt(1)).setText(v.nickname + "\n" + v.caption + "\n\n▶ " + v.views + "   ♥ " + v.likes + "   💬 " + v.comments);
        cover((ImageView) r.getChildAt(0), v.coverUrl);
        return r;
    }

    private void cover(final ImageView img, final String url) {
        img.setTag(url);
        Bitmap cached = covers.get(url);
        img.setImageBitmap(cached);
        if (cached != null || url.length() == 0) return;
        net.execute(new Runnable() {
            public void run() {
                try {
                    URLConnection c = new URL(url).openConnection();
                    c.setConnectTimeout(10000);
                    c.setReadTimeout(10000);
                    BitmapFactory.Options o = new BitmapFactory.Options();
                    o.inSampleSize = 2;
                    InputStream in = c.getInputStream();
                    final Bitmap bm = BitmapFactory.decodeStream(in, null, o);
                    in.close();
                    if (bm == null) return;
                    covers.put(url, bm);
                    ui.post(new Runnable() { public void run() { if (url.equals(img.getTag())) img.setImageBitmap(bm); } });
                } catch (Exception ignored) { }
            }
        });
    }

    private void search() {
        final String q = input.getText().toString().trim();
        if (q.length() == 0) return;
        if (q.matches("(?i)^https?://.*")) {
            Intent play = new Intent(MainActivity.this, PlayerActivity.class);
            play.putExtra("shareUrl", q);
            startActivity(play);
            return;
        }
        ((InputMethodManager) getSystemService(INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(input.getWindowToken(), 0);
        final int gen = ++generation;
        dropWeb();
        items.clear();
        adapter.notifyDataSetChanged();
        more.setVisibility(View.GONE);
        uid = null;
        loading = false;
        if (q.matches("\\d+")) { uid = q; load(); return; }
        status.setText("Ищу автора…");
        net.execute(new Runnable() {
            public void run() {
                String found = null;
                try { found = Api.findUid(q); } catch (Exception ignored) { }
                final String f = found;
                ui.post(new Runnable() {
                    public void run() {
                        if (gen != generation || isFinishing()) return;
                        if (f != null) { uid = f; load(); } else findInBrowser(q, gen);
                    }
                });
            }
        });
    }

    /** Если uid нет в HTML, открываем страницу в скрытом WebView и читаем после выполнения скриптов. */
    private void findInBrowser(String name, final int gen) {
        try {
            web = new WebView(this);
            web.getSettings().setJavaScriptEnabled(true);
            web.getSettings().setAllowFileAccess(false);
            web.setWebViewClient(new WebViewClient());
            web.loadUrl(Api.profileUrl(name));
        } catch (Exception e) { status.setText("Не удалось открыть профиль: " + e.getMessage()); return; }
        poll(gen, 0);
    }

    private void poll(final int gen, final int attempt) {
        ui.postDelayed(new Runnable() {
            public void run() {
                if (gen != generation || web == null) return;
                web.evaluateJavascript("(window.data&&window.data.userinfo&&window.data.userinfo.uid)||''", new ValueCallback<String>() {
                    public void onReceiveValue(String s) {
                        if (gen != generation || web == null) return;
                        String id = s == null ? "" : s.replace("\\\"", "");
                        if (id.matches("\\d+")) { dropWeb(); uid = id; load(); }
                        else if (attempt < 15) poll(gen, attempt + 1);
                        else { dropWeb(); status.setText("Автор не найден. Проверьте имя или введите числовой uid."); }
                    }
                });
            }
        }, 1000);
    }

    private void dropWeb() {
        if (web != null) { web.destroy(); web = null; }
    }

    private void load() {
        if (uid == null || loading) return;
        loading = true;
        final int gen = generation;
        final String id = uid;
        final String last = items.isEmpty() ? "" : items.get(items.size() - 1).postId;
        status.setText("Загрузка…");
        net.execute(new Runnable() {
            public void run() {
                try {
                    final List<Api.Video> page = Api.videos(id, last);
                    ui.post(new Runnable() {
                        public void run() {
                            if (gen != generation) return;
                            loading = false;
                            items.addAll(page);
                            adapter.notifyDataSetChanged();
                            more.setVisibility(page.isEmpty() ? View.GONE : View.VISIBLE);
                            status.setText(items.isEmpty() ? "Публичных видео не найдено." : "Видео: " + items.size());
                        }
                    });
                } catch (final Exception e) {
                    ui.post(new Runnable() {
                        public void run() {
                            if (gen != generation) return;
                            loading = false;
                            status.setText("Ошибка: " + e.getMessage() + "\n(долгий тап — скопировать отчёт)");
                        }
                    });
                }
            }
        });
    }

    @Override protected void onDestroy() {
        generation++;
        dropWeb();
        net.shutdownNow();
        super.onDestroy();
    }
}