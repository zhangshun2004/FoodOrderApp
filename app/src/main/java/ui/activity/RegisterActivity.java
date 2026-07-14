package com.example.foodorder.ui.activity;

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
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etPhone, etPassword, etConfirmPassword;
    private Button btnRegister;
    private TextView tvLogin;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etRegisterName);
        etPhone = findViewById(R.id.etRegisterPhone);
        etPassword = findViewById(R.id.etRegisterPassword);
        etConfirmPassword = findViewById(R.id.etRegisterConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        btnRegister.setOnClickListener(v -> register());

        tvLogin.setOnClickListener(v -> {
            finish();
        });
    }

    private void register() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // 验证输入
        if (name.isEmpty()) {
            Toast.makeText(this, "请输入用户名", Toast.LENGTH_SHORT).show();
            return;
        }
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
        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "两次输入的密码不一致", Toast.LENGTH_SHORT).show();
            return;
        }

        // 禁用按钮
        btnRegister.setEnabled(false);
        btnRegister.setText("注册中...");

        // ====== 在子线程中执行数据库操作 ======
        executor.execute(() -> {
            UserDao userDao = AppDatabase.getInstance(this).userDao();

            // 检查手机号是否已注册
            int count = userDao.checkPhoneExists(phone);

            runOnUiThread(() -> {
                if (count > 0) {
                    btnRegister.setEnabled(true);
                    btnRegister.setText("注册");
                    Toast.makeText(this, "该手机号已注册，请直接登录", Toast.LENGTH_LONG).show();
                    return;
                }

                // 创建新用户（在子线程中执行）
                executor.execute(() -> {
                    User newUser = new User();
                    newUser.setName(name);
                    newUser.setPhone(phone);
                    newUser.setPassword(password);
                    newUser.setAvatar("https://picsum.photos/200/200?random=" + System.currentTimeMillis());
                    newUser.setPoints(50);
                    newUser.setLevel("普通会员");
                    newUser.setCreateTime(new Date());
                    newUser.setLoggedIn(false);

                    long userId = userDao.insertUser(newUser);

                    runOnUiThread(() -> {
                        btnRegister.setEnabled(true);
                        btnRegister.setText("注册");

                        if (userId > 0) {
                            Toast.makeText(this, "注册成功！请登录", Toast.LENGTH_LONG).show();
                            finish();
                        } else {
                            Toast.makeText(this, "注册失败，请重试", Toast.LENGTH_SHORT).show();
                        }
                    });
                });
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}