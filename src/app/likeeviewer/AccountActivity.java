package app.likeeviewer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

public class AccountActivity extends Activity {
    private LinearLayout root;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        setTitle("Мой аккаунт");
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int p = (int) (16 * getResources().getDisplayMetrics().density);
        root.setPadding(p, p, p, p);
        ScrollView s = new ScrollView(this);
        s.addView(root);
        setContentView(s);
        Session.restore(this);
        render("");
    }

    private Button button(String title, View.OnClickListener l) {
        Button x = new Button(this);
        x.setText(title);
        x.setOnClickListener(l);
        root.addView(x);
        return x;
    }

    private TextView text(String value) {
        TextView t = new TextView(this);
        t.setText(value);
        root.addView(t);
        return t;
    }

    private void render(String message) {
        root.removeAllViews();
        final String uid = Session.uid(this);
        if (uid != null) {
            text("В приложении сохранена API-сессия. uid: " + uid);
            final TextView status = text(message);
            button("Мои видео", new View.OnClickListener() {
                public void onClick(View v) {
                    startActivity(new Intent(AccountActivity.this, MainActivity.class).putExtra("uid", uid));
                }
            });
            button("Проверить API-сессию", new View.OnClickListener() {
                public void onClick(View v) {
                    status.setText("Проверяю…");
                    new Thread() {
                        public void run() {
                            String r = "Сессия действует.";
                            try { Api.checkSession(); } catch (Exception e) { r = "Ошибка: " + e.getMessage(); }
                            final String result = r;
                            runOnUiThread(new Runnable() {
                                public void run() { status.setText(result); }
                            });
                        }
                    }.start();
                }
            });
            button("Выйти из API-сессии", new View.OnClickListener() {
                public void onClick(View v) {
                    Session.clear(AccountActivity.this);
                    render("Локальная API-сессия удалена.");
                }
            });
        } else {
            text("Войти через официальный сайт Likee");
            text("Откроется веб-страница Likee. Вводите почту, код подтверждения и пароль (если сайт его запросит) только на домене Likee. Приложение не перехватывает эти данные.");
            button("Открыть Likee и войти", new View.OnClickListener() {
                public void onClick(View v) {
                    startActivity(new Intent(AccountActivity.this, LikeeWebLoginActivity.class));
                }
            });
            text("Примечание: вход на сайте сохраняется в WebView как веб-сессия. Он не превращается автоматически в API-токен приложения; получение API-сессии поддерживается только после реализации официального обмена токенами.");
        }
    }
}
