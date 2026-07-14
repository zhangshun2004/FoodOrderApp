package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.dao.UserDao;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.model.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {

    private EditText etPhone, etPassword;
    private Button btnLogin;
    private TextView tvRegister, tvForgotPassword;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etPhone = findViewById(R.id.etLoginPhone);
        etPassword = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);

        btnLogin.setOnClickListener(v -> login());

        tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        tvForgotPassword.setOnClickListener(v -> {
            startActivity(new Intent(this, ForgotPasswordActivity.class));
        });

        // 检查是否已登录
        checkLoginStatus();
    }

    private void checkLoginStatus() {
        executor.execute(() -> {
            User currentUser = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
            if (currentUser != null) {
                runOnUiThread(() -> {
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.putExtra("user_id", currentUser.getId());
                    startActivity(intent);
                    finish();
                });
            }
        });
    }

    private void login() {
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (phone.isEmpty()) {
            Toast.makeText(this, "请输入手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (phone.length() != 11) {
            Toast.makeText(this, "请输入正确的11位手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.isEmpty()) {
            Toast.makeText(this, "请输入密码", Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.length() < 6) {
            Toast.makeText(this, "密码长度不能少于6位", Toast.LENGTH_SHORT).show();
            return;
        }

        btnLogin.setEnabled(false);
        btnLogin.setText("登录中...");

        executor.execute(() -> {
            UserDao userDao = AppDatabase.getInstance(this).userDao();
            User user = userDao.login(phone, password);

            runOnUiThread(() -> {
                btnLogin.setEnabled(true);
                btnLogin.setText("登录");

                if (user != null) {
                    // 登录成功（在子线程中更新状态）
                    executor.execute(() -> {
                        userDao.updateLoginStatus(user.getId(), true);
                    });
                    Toast.makeText(this, "登录成功！欢迎 " + user.getName(), Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.putExtra("user_id", user.getId());
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "手机号或密码错误，请重新输入", Toast.LENGTH_LONG).show();
                }
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}