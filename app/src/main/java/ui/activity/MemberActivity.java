package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.databinding.ActivityMemberBinding;
import com.example.foodorder.model.MemberLevel;
import com.example.foodorder.model.User;
import com.example.foodorder.utils.MemberManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MemberActivity extends AppCompatActivity {

    private ActivityMemberBinding binding;
    private long currentUserId = -1;
    private int currentPoints = 0;
    private String currentLevel = "普通会员";
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMemberBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        loadUserData();

        binding.btnCheckIn.setOnClickListener(v -> checkIn());
        binding.btnExchange.setOnClickListener(v -> {
            startActivity(new Intent(this, ExchangeActivity.class));
        });
    }

    private void loadUserData() {
        executor.execute(() -> {
            User user = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
            runOnUiThread(() -> {
                if (user != null) {
                    currentUserId = user.getId();
                    currentPoints = user.getPoints();
                    currentLevel = user.getLevel();
                    checkLevelUp(user);
                } else {
                    Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        });
    }

    private void checkLevelUp(User user) {
        MemberManager.checkAndUpdateLevel(this, user.getId(), new MemberManager.LevelUpCallback() {
            @Override
            public void onLevelUp(String oldLevel, String newLevel, int points) {
                // 晋升成功，在主线程更新UI
                runOnUiThread(() -> {
                    showLevelUpAnimation(oldLevel, newLevel);
                    updateUI();
                });
            }

            @Override
            public void onLevelUnchanged(String currentLevel) {
                // 等级未变化，在主线程更新UI
                runOnUiThread(() -> {
                    updateUI();
                });
            }
        });
    }

    private void updateUI() {
        // 获取等级进度
        MemberManager.LevelProgress progress = MemberManager.getLevelProgress(currentPoints);

        binding.tvLevel.setText(MemberLevel.getLevelIcon(currentLevel) + " " + currentLevel);
        binding.tvPoints.setText(currentPoints + " 积分");
        binding.tvLevelBenefits.setText("权益：" + MemberLevel.getLevelBenefits(currentLevel));

        // 进度条
        binding.progressBar.setProgress(progress.progress);

        // 下一等级信息
        if (currentPoints >= MemberLevel.POINTS_BLACK) {
            binding.tvPointsToNext.setText("🏆 已达最高等级！");
        } else {
            binding.tvPointsToNext.setText("距离 " + progress.nextLevel + " 还需 " +
                    (progress.nextLevelPoints - currentPoints) + " 积分");
        }

        // 设置等级颜色
        int color = MemberLevel.getLevelColor(currentLevel);
        binding.tvLevel.setTextColor(color);
    }

    private void showLevelUpAnimation(String oldLevel, String newLevel) {
        String message = "🎉 恭喜你晋升为 " + newLevel + "！\n\n" +
                "从 " + oldLevel + " 升级到 " + newLevel + "\n" +
                "当前积分：" + currentPoints + "\n" +
                "权益：" + MemberLevel.getLevelBenefits(newLevel);

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("🌟 等级晋升！")
                .setMessage(message)
                .setPositiveButton("太棒了！", (dialog, which) -> {
                    Animation anim = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
                    binding.tvLevel.startAnimation(anim);
                })
                .setCancelable(false)
                .show();

        Toast.makeText(this, "🎉 恭喜晋升为 " + newLevel + "！", Toast.LENGTH_LONG).show();
    }

    private void checkIn() {
        if (currentUserId <= 0) {
            Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
            return;
        }

        binding.btnCheckIn.setEnabled(false);
        binding.btnCheckIn.setText("签到中...");

        executor.execute(() -> {
            User user = AppDatabase.getInstance(this).userDao().getUserById(currentUserId);
            long lastTime = user.getLastCheckInTime();
            long currentTime = System.currentTimeMillis();

            if (lastTime > 0 && (currentTime - lastTime) < 24 * 60 * 60 * 1000) {
                runOnUiThread(() -> {
                    binding.btnCheckIn.setEnabled(true);
                    binding.btnCheckIn.setText("📅 每日签到");
                    Toast.makeText(this, "今天已签到，明天再来吧", Toast.LENGTH_SHORT).show();
                });
                return;
            }

            // 增加积分
            AppDatabase.getInstance(this).userDao().addPoints(currentUserId, 10);
            AppDatabase.getInstance(this).userDao().updateCheckInTime(currentUserId, currentTime);

            User updatedUser = AppDatabase.getInstance(this).userDao().getUserById(currentUserId);

            runOnUiThread(() -> {
                binding.btnCheckIn.setEnabled(true);
                binding.btnCheckIn.setText("📅 每日签到");

                if (updatedUser != null) {
                    currentPoints = updatedUser.getPoints();
                    currentLevel = updatedUser.getLevel();
                    updateUI();
                    Toast.makeText(this, "签到成功！获得10积分", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserData();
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