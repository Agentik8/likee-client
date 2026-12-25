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
    private EditText emailField;
    private EditText passwordField;
    private CheckBox terms;
    private Button loginButton;
    private TextView status;
    private EditText interApiKeyField;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        setTitle("Мой аккаунт");
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int p = (int) (18 * getResources().getDisplayMetrics().density);
        root.setPadding(p, p, p, p);
        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
        OriginalSdkBridge.bind();
        Session.restore(this);
        render("");
    }

    private TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setPadding(0, 0, 0, dp(10));
        root.addView(t);
        return t;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private EditText field(String hint, int inputType) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setHint(hint);
        e.setInputType(inputType);
        root.addView(e, new LinearLayout.LayoutParams(-1, -2));
        return e;
    }

    private Button button(String title, View.OnClickListener listener) {
        Button b = new Button(this);
        b.setText(title);
        b.setOnClickListener(listener);
        root.addView(b);
        return b;
    }

    private void render(String message) {
        root.removeAllViews();
        text("Оригинальный вход Likee", 18);
        text("Для получения серверных MP4-ссылок авторизуйтесь через оригинальный SDK Likee. Выберите вход по email и одноразовому коду.", 13);
        button("Войти через Likee по email и коду", new View.OnClickListener() {
            public void onClick(View v) {
                try {
                    Intent login = new Intent().setClassName(getPackageName(), "sg.bigo.live.login.LoginActivity");
                    startActivity(login);
                } catch (Exception e) {
                    Toast.makeText(AccountActivity.this, "Экран входа Likee недоступен: " + e.getClass().getSimpleName(), Toast.LENGTH_LONG).show();
                }
            }
        });
        text("API-сессия Viewer и сессия оригинального SDK хранятся отдельно.", 12);
        text("Resolver MP4 (InterAPI)", 18);
        text("Ключ хранится на устройстве в зашифрованном виде (Android Keystore) и передаётся только api.interapi.dev в заголовке X-API-Key. Ключ Likee не используется.", 13);
        interApiKeyField = field("InterAPI API key (пусто — удалить)", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        interApiKeyField.setText("");
        text(Session.hasInterApiKey(this) ? "Сохранённый ключ: есть (значение скрыто)." : "Сохранённый ключ: отсутствует.", 13);
        button("Сохранить ключ InterAPI", new View.OnClickListener() {
            public void onClick(View v) {
                final String value = interApiKeyField.getText().toString().trim();
                try {
                    Session.saveInterApiKey(AccountActivity.this, value);
                    render(value.length() == 0 ? "Ключ InterAPI удалён." : "Ключ InterAPI сохранён зашифрованным.");
                } catch (Exception e) {
                    render("Не удалось сохранить ключ InterAPI: " + e.getClass().getSimpleName());
                }
            }
        });
        final String uid = Session.uid(this);
        if (uid != null) {
            text("API-сессия сохранена. UID: " + uid, 16);
            status = text(message, 14);
            button("Мои видео", new View.OnClickListener() {
                public void onClick(View v) {
                    startActivity(new Intent(AccountActivity.this, MainActivity.class).putExtra("uid", uid));
                }
            });
            button("Проверить API-сессию", new View.OnClickListener() {
                public void onClick(View v) {
                    status.setText("Проверяю…");
                    new Thread(new Runnable() {
                        public void run() {
                            String result = "Сессия действует.";
                            try { Api.checkSession(); }
                            catch (Exception e) { result = "Ошибка проверки: " + e.getMessage(); }
                            final String value = result;
                            runOnUiThread(new Runnable() {
                                public void run() { if (status != null) status.setText(value); }
                            });
                        }
                    }).start();
                }
            });
            button("Выйти", new View.OnClickListener() {
                public void onClick(View v) {
                    Session.clear(AccountActivity.this);
                    render("Локальная API-сессия удалена.");
                }
            });
            return;
        }

        text("Вход в Likee", 24);
        text("Войдите по email и паролю. Данные отправляются напрямую на API Likee по HTTPS; WebView и сайт не используются.", 14);
        emailField = field("Email", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        passwordField = field("Пароль", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        terms = new CheckBox(this);
        terms.setText("Я принимаю условия использования и политику конфиденциальности Likee.");
        root.addView(terms);
        status = text(message.length() == 0 ? " " : message, 14);
        loginButton = button("Войти", new View.OnClickListener() {
            public void onClick(View v) { submitLogin(); }
        });
        text("Примечание: вход по одноразовому коду email и этап указания года рождения пока не подключены. Используется подтверждённый API-вариант входа по email и паролю.", 12);
    }

    private void submitLogin() {
        final String email = emailField.getText().toString().trim();
        final String password = passwordField.getText().toString();
        if (!email.matches("(?i)^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$")) {
            status.setText("Введите корректный email.");
            return;
        }
        if (password.length() == 0) {
            status.setText("Введите пароль.");
            return;
        }
        if (!terms.isChecked()) {
            status.setText("Для продолжения подтвердите согласие с условиями и политикой конфиденциальности.");
            return;
        }
        loginButton.setEnabled(false);
        status.setText("Выполняется вход…");
        final String country = Locale.getDefault().getCountry().length() == 0 ? "US" : Locale.getDefault().getCountry();
        final String language = Locale.getDefault().getLanguage();
        final String deviceId = Session.device(this);
        new Thread(new Runnable() {
            public void run() {
                String result;
                boolean success = false;
                try {
                    String[] session = Api.login(email, password, country, language, deviceId);
                    Session.save(AccountActivity.this, session[0], session[1]);
                    result = "Вход выполнен.";
                    success = true;
                } catch (Exception e) {
                    result = "Не удалось войти: " + e.getMessage();
                }
                final String message = result;
                final boolean loggedIn = success;
                runOnUiThread(new Runnable() {
                    public void run() {
                        if (loggedIn) render(message);
                        else {
                            status.setText(message);
                            loginButton.setEnabled(true);
                        }
                    }
                });
            }
        }).start();
    }
}
