package app.likeeviewer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.*;
import android.widget.*;
import java.util.Locale;

public class AccountActivity extends Activity {
    private LinearLayout root;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        // Запрет снимков экрана и показа в списке приложений.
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

    private TextView text(String s) {
        TextView t = new TextView(this);
        t.setText(s);
        root.addView(t);
        return t;
    }

    private void render(String message) {
        root.removeAllViews();
        final String uid = Session.uid(this);
        if (uid != null) {
            text("Вы вошли. Ваш uid: " + uid);
            final TextView status = text(message);
            button("Мои видео", new View.OnClickListener() {
                public void onClick(View v) {
                    startActivity(new Intent(AccountActivity.this, MainActivity.class).putExtra("uid", uid));
                }
            });
            button("Проверить вход", new View.OnClickListener() {
                public void onClick(View v) {
                    status.setText("Проверяю…");
                    new Thread() {
                        public void run() {
                            String r = "Сессия действует.";
                            try { Api.checkSession(); } catch (Exception e) { r = "Ошибка: " + e.getMessage(); }
                            final String result = r;
                            runOnUiThread(new Runnable() { public void run() { status.setText(result); } });
                        }
                    }.start();
                }
            });
            button("Выйти (удалить ключ с телефона)", new View.OnClickListener() {
                public void onClick(View v) { Session.clear(AccountActivity.this); render("Вы вышли."); }
            });
            return;
        }
        text("Это неофициальное приложение, и вход не проверен на настоящем сервере. Likee может отклонить вход "
                + "или ограничить аккаунт за сторонний клиент.\n\nПароль уходит только на api.like-video.com по HTTPS и не сохраняется.");
        final EditText account = new EditText(this);
        account.setHint("Эл. почта или телефон (+7…)");
        account.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        root.addView(account);
        final EditText password = new EditText(this);
        password.setHint("Пароль");
        password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        root.addView(password);
        final TextView status = new TextView(this);
        status.setText(message);
        final Button[] go = new Button[1];
        go[0] = button("Войти", new View.OnClickListener() {
            public void onClick(View v) {
                final String a = account.getText().toString().trim();
                final String pw = password.getText().toString();
                if (a.length() == 0 || pw.length() == 0) return;
                password.setText("");
                go[0].setEnabled(false);
                status.setText("Вход…");
                Locale l = Locale.getDefault();
                final String country = l.getCountry().length() == 2 ? l.getCountry() : "RU";
                final String language = l.getLanguage();
                new Thread() {
                    public void run() {
                        String error = null;
                        try {
                            String[] k = Api.login(a, pw, country, language, Session.device(AccountActivity.this));
                            Session.save(AccountActivity.this, k[0], k[1]);
                        } catch (Exception e) {
                            error = "Ошибка входа: " + e.getMessage();
                            Diag.add("Ошибка входа: " + e.getClass().getSimpleName());
                        }
                        final String result = error;
                        runOnUiThread(new Runnable() {
                            public void run() {
                                if (isDestroyed()) return;
                                if (result == null) render("");
                                else { status.setText(result); go[0].setEnabled(true); }
                            }
                        });
                    }
                }.start();
            }
        });
        root.addView(status);
    }
}
