package com.example.foodorder.ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityReservationBinding;
import com.example.foodorder.model.Merchant;
import com.example.foodorder.model.QueueItem;
import com.example.foodorder.model.User;
import com.example.foodorder.database.AppDatabase;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ReservationActivity extends AppCompatActivity {

    private ActivityReservationBinding binding;
    private Merchant merchant;
    private int queueNumber = 0;
    private int peopleCount = 2;
    private String myQueueNumber = "";
    private Random random = new Random();
    private ExecutorService executor = Executors.newSingleThreadExecutor();
    private long currentUserId = -1;
    private android.os.Handler handler = new android.os.Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReservationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 获取商家信息
        merchant = (Merchant) getIntent().getSerializableExtra("merchant");
        if (merchant == null) {
            Toast.makeText(this, "请先选择商家", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 获取当前用户
        loadCurrentUser();

        // 显示商家信息
        displayMerchantInfo();

        // 设置人数选择
        setupPeopleSelector();

        // 取号按钮
        binding.btnTakeNumber.setOnClickListener(v -> takeNumber());

        // 查看排队状态
        binding.btnCheckStatus.setOnClickListener(v -> checkStatus());

        // 取消排队按钮
        binding.btnCancelQueue.setOnClickListener(v -> cancelQueue());
    }

    private void loadCurrentUser() {
        executor.execute(() -> {
            User user = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
            runOnUiThread(() -> {
                if (user != null) {
                    currentUserId = user.getId();
                } else {
                    Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        });
    }

    private void displayMerchantInfo() {
        binding.tvMerchantName.setText("🏪 " + merchant.getName());
        binding.tvMerchantAddress.setText("📍 " + merchant.getAddress());
        binding.tvMerchantPhone.setText("📞 " + merchant.getPhone());
        binding.tvMerchantHours.setText("🕐 " + merchant.getBusinessHours());

        // 模拟排队人数（随机变化）
        queueNumber = merchant.getQueueCount() + random.nextInt(5);
        binding.tvQueueCount.setText(String.valueOf(queueNumber));
        binding.tvWaitTime.setText("约 " + (queueNumber * 5 + 10) + " 分钟");
    }

    private void setupPeopleSelector() {
        binding.rgPeople.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbPeople1) {
                peopleCount = 1;
            } else if (checkedId == R.id.rbPeople2) {
                peopleCount = 2;
            } else if (checkedId == R.id.rbPeople3) {
                peopleCount = 3;
            } else if (checkedId == R.id.rbPeople4) {
                peopleCount = 4;
            } else if (checkedId == R.id.rbPeople5) {
                peopleCount = 5;
            } else if (checkedId == R.id.rbPeople6) {
                peopleCount = 6;
            }
            // 根据人数更新预计等待时间
            int waitTime = queueNumber * 5 + peopleCount * 2 + 5;
            binding.tvWaitTime.setText("约 " + waitTime + " 分钟");
        });
    }

    private void takeNumber() {
        if (currentUserId <= 0) {
            Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
            return;
        }

        // 生成排队号（A001, A002, ...）
        int number = random.nextInt(50) + 1;
        myQueueNumber = "A" + String.format("%03d", number);

        // 计算预计等待时间
        int waitTime = queueNumber * 5 + peopleCount * 2 + 5;

        // 创建排队记录
        QueueItem queueItem = new QueueItem();
        queueItem.setMerchantId(merchant.getId());
        queueItem.setUserId(currentUserId);
        queueItem.setQueueNumber(myQueueNumber);
        queueItem.setPeopleCount(peopleCount);
        queueItem.setStatus("等待中");
        queueItem.setCreateTime(new Date());
        queueItem.setEstimatedWaitTime(waitTime);

        binding.tvMyNumber.setText(myQueueNumber);
        binding.tvQueueStatus.setText("取号成功！前面还有 " + queueNumber + " 桌，预计等待 " + waitTime + " 分钟");
        binding.btnTakeNumber.setEnabled(false);
        binding.btnTakeNumber.setText("已取号");
        binding.btnCancelQueue.setVisibility(View.VISIBLE);

        Toast.makeText(this, "取号成功！您的号码是 " + myQueueNumber, Toast.LENGTH_LONG).show();

        // 模拟叫号进度（每5秒更新一次）
        simulateQueueProgress();
    }

    private void simulateQueueProgress() {
        // 模拟叫号进度
        handler.postDelayed(new Runnable() {
            int progress = 0;
            int currentQueue = queueNumber;

            @Override
            public void run() {
                if (progress < 3 && currentQueue > 0) {
                    progress++;
                    currentQueue -= random.nextInt(3) + 1;
                    if (currentQueue < 0) currentQueue = 0;
                    binding.tvQueueCount.setText(String.valueOf(currentQueue));
                    int waitTime = currentQueue * 5 + peopleCount * 2 + 5;
                    binding.tvWaitTime.setText("约 " + waitTime + " 分钟");
                    binding.tvQueueStatus.setText("正在排队中... 前面还有 " + currentQueue + " 桌");

                    handler.postDelayed(this, 5000);
                } else if (currentQueue <= 0) {
                    // 叫号成功
                    binding.tvQueueStatus.setText("🎉 到您了！请前往就餐！");
                    binding.tvMyNumber.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
                    Toast.makeText(ReservationActivity.this, "🎉 叫号成功！请前往就餐", Toast.LENGTH_LONG).show();
                }
            }
        }, 3000);
    }

    private void checkStatus() {
        if (myQueueNumber.isEmpty()) {
            Toast.makeText(this, "您还没有取号", Toast.LENGTH_SHORT).show();
            return;
        }

        String time = new SimpleDateFormat("HH:mm:ss", Locale.CHINA).format(new Date());
        Toast.makeText(this, "当前时间：" + time + "\n您的号码：" + myQueueNumber + "\n请留意叫号通知", Toast.LENGTH_LONG).show();
    }

    // ====== 取消排队（改为 private 方法，不使用 View 参数） ======
    private void cancelQueue() {
        if (myQueueNumber.isEmpty()) {
            Toast.makeText(this, "您还没有取号", Toast.LENGTH_SHORT).show();
            return;
        }

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("取消排队")
                .setMessage("确定要取消排队吗？")
                .setPositiveButton("确定取消", (dialog, which) -> {
                    myQueueNumber = "";
                    binding.tvMyNumber.setText("还未取号");
                    binding.tvMyNumber.setBackgroundColor(getResources().getColor(android.R.color.transparent));
                    binding.tvQueueStatus.setText("已取消排队，可重新取号");
                    binding.btnTakeNumber.setEnabled(true);
                    binding.btnTakeNumber.setText("取号");
                    binding.btnCancelQueue.setVisibility(View.GONE);
                    Toast.makeText(this, "已取消排队", Toast.LENGTH_SHORT).show();
                    // 停止模拟叫号
                    handler.removeCallbacksAndMessages(null);
                })
                .setNegativeButton("返回", null)
                .show();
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
        handler.removeCallbacksAndMessages(null);
    }
}