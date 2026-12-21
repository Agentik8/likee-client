package app.likeeviewer;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.net.Uri;

public class LikeeWebLoginActivity extends Activity {
    private WebView web;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setTitle("Официальный вход Likee");

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        TextView note = new TextView(this);
        note.setPadding(16, 10, 16, 10);
        note.setText("Вход выполняется на сайте Likee. Приложение не читает и не перехватывает пароль или код подтверждения.");
        root.addView(note);

        web = new WebView(this);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(web, false);
        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri u = request.getUrl();
                String host = u.getHost() == null ? "" : u.getHost().toLowerCase();
                if ("likee.video".equals(host) || host.endsWith(".likee.video")
                        || "like.video".equals(host) || host.endsWith(".like.video")) return false;
                Toast.makeText(LikeeWebLoginActivity.this, "Внешний сайт будет открыт вне окна входа.", Toast.LENGTH_SHORT).show();
                return true;
            }
        });
        root.addView(web, new LinearLayout.LayoutParams(-1, 0, 1));
        Button done = new Button(this);
        done.setText("Закрыть");
        done.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { finish(); } });
        root.addView(done);
        setContentView(root);

        if (state == null) web.loadUrl("https://likee.video/");
        else web.restoreState(state);
    }

    @Override protected void onSaveInstanceState(Bundle out) {
        if (web != null) web.saveState(out);
        super.onSaveInstanceState(out);
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (web != null) {
            web.stopLoading();
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }
}
