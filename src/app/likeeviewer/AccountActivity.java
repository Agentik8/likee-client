package app.likeeviewer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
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
                            runOnUiThread(new Runnable() {
                                public void run() { status.setText(result); }
                            });
                        }
                    }.start();
                }
            });
            button("Выйти (удалить ключ с телефона)", new View.OnClickListener() {
                public void onClick(View v) {
                    Session.clear(AccountActivity.this);
                    render("Вы вышли.");
                }
            });
            return;
        }

        text("Вход только по электронной почте. Укажите адрес, затем код из письма. Пароль вводится только если его отдельно запросит Likee.");
        final EditText email = new EditText(this);
        email.setHint("Электронная почта");
        email.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        root.addView(email);
        final TextView status = text(message);
        final LinearLayout[] secondStep = new LinearLayout[1];

        button("Продолжить", new View.OnClickListener() {
            public void onClick(View v) {
                final String address = email.getText().toString().trim();
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(address).matches()) {
                    status.setText("Введите корректный адрес электронной почты.");
                    return;
                }
                if (secondStep[0] != null) root.removeView(secondStep[0]);
                LinearLayout panel = new LinearLayout(AccountActivity.this);
                panel.setOrientation(LinearLayout.VERTICAL);
                TextView label = new TextView(AccountActivity.this);
                label.setText("Адрес: " + address + "\nВведите код подтверждения из письма.");
                panel.addView(label);
                EditText code = new EditText(AccountActivity.this);
                code.setHint("Код из письма");
                code.setInputType(InputType.TYPE_CLASS_NUMBER);
                panel.addView(code);
                EditText password = new EditText(AccountActivity.this);
                password.setHint("Пароль (если Likee его запросил)");
                password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                panel.addView(password);
                TextView limitation = new TextView(AccountActivity.this);
                limitation.setText("Отправка и проверка кода пока недоступны: подтверждённый метод Likee для email-кода не установлен. Введённые данные не отправляются и не сохраняются.");
                panel.addView(limitation);
                Button confirm = new Button(AccountActivity.this);
                confirm.setText("Подтвердить код");
                confirm.setEnabled(false);
                panel.addView(confirm);
                root.addView(panel);
                secondStep[0] = panel;
                status.setText("Форма подготовлена. Серверная авторизация по коду ещё не подключена.");
            }
        });
    }
}
