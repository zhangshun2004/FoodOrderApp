package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.foodorder.R;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.databinding.ActivityOrderListBinding;
import com.example.foodorder.model.Order;
import com.example.foodorder.model.User;
import com.google.android.material.tabs.TabLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OrderListActivity extends AppCompatActivity {

    private ActivityOrderListBinding binding;
    private OrderAdapter adapter;
    private List<Order> allOrders = new ArrayList<>();
    private List<Order> filteredOrders = new ArrayList<>();
    private long currentUserId = -1;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOrderListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 获取当前用户ID
        loadCurrentUser();

        adapter = new OrderAdapter();
        binding.rvOrders.setLayoutManager(new LinearLayoutManager(this));
        binding.rvOrders.setAdapter(adapter);

        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                String status = tab.getText().toString();
                filterOrders(status);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void loadCurrentUser() {
        executor.execute(() -> {
            User user = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
            runOnUiThread(() -> {
                if (user != null) {
                    currentUserId = user.getId();
                    // 加载订单
                    loadOrdersFromDatabase();
                } else {
                    Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        });
    }

    // ====== 从数据库加载订单（使用同步查询） ======
    private void loadOrdersFromDatabase() {
        if (currentUserId <= 0) return;

        executor.execute(() -> {
            try {
                // 使用同步查询方法
                List<Order> orders = AppDatabase.getInstance(this)
                        .orderDao()
                        .getOrdersByUserSync(currentUserId);

                runOnUiThread(() -> {
                    allOrders.clear();
                    if (orders != null && !orders.isEmpty()) {
                        allOrders.addAll(orders);
                    } else {
                        // 如果没有订单，显示空状态或生成示例数据
                        generateSampleOrders();
                    }
                    // 默认显示全部
                    filterOrders("全部");
                });
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    Toast.makeText(this, "加载订单失败：" + e.getMessage(), Toast.LENGTH_SHORT).show();
                    generateSampleOrders();
                    filterOrders("全部");
                });
            }
        });
    }

    // ====== 生成示例订单（仅当数据库为空时） ======
    private void generateSampleOrders() {
        String[] statuses = {"已完成", "配送中", "待接单", "已完成"};
        String[] items = {
                "招牌牛肉面 x1，鲜榨橙汁 x1",
                "宫保鸡丁饭 x1，蔬菜沙拉 x1",
                "清蒸鲈鱼 x1，番茄蛋花汤 x1",
                "麻婆豆腐 x1，米饭 x2"
        };
        double[] prices = {53.0, 50.0, 70.0, 36.0};

        for (int i = 0; i < 4; i++) {
            Order order = new Order();
            order.setId(i + 1);
            order.setOrderNumber("SAMPLE" + String.format("%08d", i + 1));
            order.setUserId(currentUserId);
            order.setStatus(statuses[i % statuses.length]);
            order.setItems(items[i % items.length]);
            order.setTotalAmount(prices[i % prices.length]);
            order.setCreateTime(new java.util.Date(System.currentTimeMillis() - i * 86400000L));
            allOrders.add(order);
        }
    }

    private void filterOrders(String status) {
        filteredOrders.clear();
        if ("全部".equals(status)) {
            filteredOrders.addAll(allOrders);
        } else {
            for (Order order : allOrders) {
                if (order.getStatus().equals(status)) {
                    filteredOrders.add(order);
                }
            }
        }
        adapter.updateData(filteredOrders);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 每次返回页面时刷新订单列表
        if (currentUserId > 0) {
            loadOrdersFromDatabase();
        }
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

    // ========== 适配器 ==========
    class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

        private List<Order> orders = new ArrayList<>();

        public void updateData(List<Order> orders) {
            this.orders = orders != null ? orders : new ArrayList<>();
            notifyDataSetChanged();
        }

        @Override
        public OrderViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_order, parent, false);
            return new OrderViewHolder(view);
        }

        @Override
        public void onBindViewHolder(OrderViewHolder holder, int position) {
            Order order = orders.get(position);
            holder.tvOrderNumber.setText(order.getOrderNumber());
            holder.tvOrderItems.setText(order.getItems());
            holder.tvOrderPrice.setText(String.format("¥%.2f", order.getTotalAmount()));
            holder.tvOrderStatus.setText(order.getStatus());

            int color;
            switch (order.getStatus()) {
                case "已完成": color = 0xFF4CAF50; break;
                case "配送中": color = 0xFFFF9800; break;
                case "待接单": color = 0xFF2196F3; break;
                case "已取消": color = 0xFF9E9E9E; break;
                default: color = 0xFF9E9E9E;
            }
            holder.tvOrderStatus.setTextColor(color);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);
            if (order.getCreateTime() != null) {
                holder.tvOrderTime.setText(sdf.format(order.getCreateTime()));
            } else {
                holder.tvOrderTime.setText("--");
            }

            // 点击进入订单详情
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(OrderListActivity.this, OrderDetailActivity.class);
                intent.putExtra("order", order);
                startActivity(intent);
            });
        }

        @Override
        public int getItemCount() { return orders.size(); }

        class OrderViewHolder extends RecyclerView.ViewHolder {
            TextView tvOrderNumber, tvOrderItems, tvOrderPrice, tvOrderStatus, tvOrderTime;

            OrderViewHolder(View itemView) {
                super(itemView);
                tvOrderNumber = itemView.findViewById(R.id.tvOrderNumber);
                tvOrderItems = itemView.findViewById(R.id.tvOrderItems);
                tvOrderPrice = itemView.findViewById(R.id.tvOrderPrice);
                tvOrderStatus = itemView.findViewById(R.id.tvOrderStatus);
                tvOrderTime = itemView.findViewById(R.id.tvOrderTime);
            }
        }
    }
}