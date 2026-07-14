package com.example.foodorder.ui.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.dao.UserDao;  // ← 添加这一行
import com.example.foodorder.database.AppDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText etPhone, etNewPassword, etConfirmPassword;
    private Button btnReset;
    private TextView tvBackToLogin;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etPhone = findViewById(R.id.etForgotPhone);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnReset = findViewById(R.id.btnResetPassword);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnReset.setOnClickListener(v -> resetPassword());

        tvBackToLogin.setOnClickListener(v -> finish());
    }

    private void resetPassword() {
        String phone = etPhone.getText().toString().trim();
        String newPassword = etNewPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // 验证输入
        if (phone.isEmpty()) {
            Toast.makeText(this, "请输入手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (phone.length() != 11) {
            Toast.makeText(this, "请输入正确的11位手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (newPassword.isEmpty()) {
            Toast.makeText(this, "请输入新密码", Toast.LENGTH_SHORT).show();
            return;
        }
        if (newPassword.length() < 6) {
            Toast.makeText(this, "密码长度不能少于6位", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!newPassword.equals(confirmPassword)) {
            Toast.makeText(this, "两次输入的密码不一致", Toast.LENGTH_SHORT).show();
            return;
        }

        btnReset.setEnabled(false);
        btnReset.setText("提交中...");

        executor.execute(() -> {
            UserDao userDao = AppDatabase.getInstance(this).userDao();

            // 检查手机号是否存在
            int count = userDao.checkPhoneExists(phone);

            runOnUiThread(() -> {
                btnReset.setEnabled(true);
                btnReset.setText("重置密码");

                if (count == 0) {
                    Toast.makeText(this, "该手机号未注册，请先注册", Toast.LENGTH_LONG).show();
                    return;
                }

                // 更新密码
                userDao.updatePassword(phone, newPassword);
                Toast.makeText(this, "密码重置成功！请登录", Toast.LENGTH_LONG).show();
                finish();
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}