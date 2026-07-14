package com.example.foodorder.ui.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityDeliveryBinding;
import java.util.Random;

public class DeliveryActivity extends AppCompatActivity {

    private ActivityDeliveryBinding binding;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDeliveryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 模拟配送信息
        binding.tvOrderId.setText("订单号：ORDER" + String.format("%08d", random.nextInt(99999999)));
        binding.tvAddress.setText("配送地址：北京市朝阳区望京SOHO T1 1001室");
        String[] statuses = {"已接单", "骑手已取餐", "配送中", "即将送达"};
        binding.tvStatus.setText("状态：" + statuses[random.nextInt(statuses.length)]);

        // 骑手信息
        String[] riders = {"王师傅", "李师傅", "张师傅", "刘师傅"};
        String[] phones = {"138****1234", "139****5678", "136****9012", "137****3456"};
        int idx = random.nextInt(riders.length);
        binding.tvRider.setText(riders[idx]);
        binding.tvRiderPhone.setText("电话：" + phones[idx]);

        // 追踪按钮
        binding.btnTrack.setOnClickListener(v ->
                Toast.makeText(this, "正在追踪配送位置...", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}