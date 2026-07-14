package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivitySettingsBinding;
import com.example.foodorder.database.AppDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SettingsActivity extends AppCompatActivity {

    private ActivitySettingsBinding binding;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 消息通知开关
        binding.switchNotification.setOnCheckedChangeListener((buttonView, isChecked) ->
                Toast.makeText(this, "通知已" + (isChecked ? "开启" : "关闭"), Toast.LENGTH_SHORT).show()
        );

        // ====== 修改密码 ======
        binding.llChangePassword.setOnClickListener(v -> {
            startActivity(new Intent(this, ChangePasswordActivity.class));
        });

        // 清除缓存
        binding.llClearCache.setOnClickListener(v -> {
            Toast.makeText(this, "缓存已清除", Toast.LENGTH_SHORT).show();
        });

        // 关于
        binding.llAbout.setOnClickListener(v ->
                Toast.makeText(this, "智慧订餐 v1.0.0\n开发语言：Java", Toast.LENGTH_LONG).show()
        );

        // 退出登录
        binding.btnLogout.setOnClickListener(v -> {
            executor.execute(() -> {
                AppDatabase.getInstance(this).userDao().logoutAll();
                runOnUiThread(() -> {
                    Toast.makeText(this, "已退出登录", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                });
            });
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