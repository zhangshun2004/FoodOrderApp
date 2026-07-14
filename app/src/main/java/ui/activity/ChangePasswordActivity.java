package com.example.foodorder.ui.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.databinding.ActivityChangePasswordBinding;
import com.example.foodorder.model.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ChangePasswordActivity extends AppCompatActivity {

    private ActivityChangePasswordBinding binding;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChangePasswordBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 提交按钮
        binding.btnSubmit.setOnClickListener(v -> changePassword());
    }

    private void changePassword() {
        String oldPassword = binding.etOldPassword.getText().toString().trim();
        String newPassword = binding.etNewPassword.getText().toString().trim();
        String confirmPassword = binding.etConfirmPassword.getText().toString().trim();

        // ====== 验证输入 ======
        if (oldPassword.isEmpty()) {
            Toast.makeText(this, "请输入当前密码", Toast.LENGTH_SHORT).show();
            binding.etOldPassword.requestFocus();
            return;
        }

        if (newPassword.isEmpty()) {
            Toast.makeText(this, "请输入新密码", Toast.LENGTH_SHORT).show();
            binding.etNewPassword.requestFocus();
            return;
        }

        if (newPassword.length() < 6) {
            Toast.makeText(this, "新密码长度不能少于6位", Toast.LENGTH_SHORT).show();
            binding.etNewPassword.requestFocus();
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            Toast.makeText(this, "两次输入的密码不一致", Toast.LENGTH_SHORT).show();
            binding.etConfirmPassword.requestFocus();
            return;
        }

        if (oldPassword.equals(newPassword)) {
            Toast.makeText(this, "新密码不能与旧密码相同", Toast.LENGTH_SHORT).show();
            binding.etNewPassword.requestFocus();
            return;
        }

        // 禁用按钮
        binding.btnSubmit.setEnabled(false);
        binding.btnSubmit.setText("修改中...");

        // ====== 验证旧密码并更新 ======
        executor.execute(() -> {
            try {
                User currentUser = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
                if (currentUser == null) {
                    runOnUiThread(() -> {
                        Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
                        finish();
                    });
                    return;
                }

                // 验证旧密码
                if (!currentUser.getPassword().equals(oldPassword)) {
                    runOnUiThread(() -> {
                        binding.btnSubmit.setEnabled(true);
                        binding.btnSubmit.setText("确认修改");
                        Toast.makeText(this, "当前密码错误，请重新输入", Toast.LENGTH_LONG).show();
                        binding.etOldPassword.requestFocus();
                        binding.etOldPassword.setText("");
                    });
                    return;
                }

                // 更新密码
                AppDatabase.getInstance(this).userDao().updatePassword(currentUser.getPhone(), newPassword);

                runOnUiThread(() -> {
                    binding.btnSubmit.setEnabled(true);
                    binding.btnSubmit.setText("确认修改");
                    Toast.makeText(this, "✅ 密码修改成功！", Toast.LENGTH_LONG).show();
                    finish();
                });

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    binding.btnSubmit.setEnabled(true);
                    binding.btnSubmit.setText("确认修改");
                    Toast.makeText(this, "修改失败：" + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}