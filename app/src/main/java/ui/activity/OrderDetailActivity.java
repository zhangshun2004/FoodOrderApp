package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityOrderDetailBinding;
import com.example.foodorder.model.Dish;
import com.example.foodorder.model.Order;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class OrderDetailActivity extends AppCompatActivity {

    private ActivityOrderDetailBinding binding;
    private Order order;
    private List<Dish> dishList = new ArrayList<>();
    private OrderDetailAdapter adapter;

    // 模拟商家和骑手信息
    private String merchantPhone = "010-88888888";
    private String riderPhone = "13800138888";
    private String merchantName = "智慧餐厅（望京店）";
    private String riderName = "王师傅";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOrderDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 获取传递的订单数据
        order = (Order) getIntent().getSerializableExtra("order");
        if (order == null) {
            Toast.makeText(this, "订单数据异常", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 解析菜品数据
        parseDishData();

        // 设置适配器
        adapter = new OrderDetailAdapter();
        binding.rvOrderItems.setLayoutManager(new LinearLayoutManager(this));
        binding.rvOrderItems.setAdapter(adapter);
        adapter.updateData(dishList);

        // 显示订单信息
        displayOrderInfo();

        // 设置按钮点击事件
        setupButtons();
    }

    private void parseDishData() {
        // 从订单的 items 字段解析菜品（格式：菜品名 x数量，菜品名 x数量）
        String itemsStr = order.getItems();
        if (itemsStr != null && !itemsStr.isEmpty()) {
            String[] itemArray = itemsStr.split("，");
            for (String item : itemArray) {
                String[] parts = item.split(" x");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    int quantity = Integer.parseInt(parts[1].trim());
                    // 创建菜品对象（使用模拟数据）
                    Dish dish = new Dish();
                    dish.setName(name);
                    dish.setPrice(getPriceByName(name));
                    dish.setQuantity(quantity);
                    dish.setLocalImageResId(getImageByName(name));
                    dishList.add(dish);
                }
            }
        }

        // 如果没有解析到数据，添加模拟数据
        if (dishList.isEmpty()) {
            dishList.add(createDish("招牌牛肉面", 38.0, R.drawable.dish_beef_noodle, 1));
            dishList.add(createDish("鲜榨橙汁", 15.0, R.drawable.dish_juice, 2));
            dishList.add(createDish("蔬菜沙拉", 18.0, R.drawable.dish_salad, 1));
        }
    }

    private double getPriceByName(String name) {
        // 根据名称获取价格（模拟）
        if (name.contains("牛肉面")) return 38.0;
        if (name.contains("鸡丁")) return 32.0;
        if (name.contains("鲈鱼")) return 58.0;
        if (name.contains("豆腐")) return 28.0;
        if (name.contains("回锅肉")) return 36.0;
        if (name.contains("鱿鱼")) return 42.0;
        if (name.contains("沙拉")) return 18.0;
        if (name.contains("土豆丝")) return 16.0;
        if (name.contains("橙汁")) return 15.0;
        if (name.contains("芒果")) return 22.0;
        if (name.contains("番茄蛋花汤")) return 12.0;
        return 20.0;
    }

    private int getImageByName(String name) {
        if (name.contains("牛肉面")) return R.drawable.dish_beef_noodle;
        if (name.contains("鸡丁")) return R.drawable.dish_chicken;
        if (name.contains("鲈鱼")) return R.drawable.dish_fish;
        if (name.contains("豆腐")) return R.drawable.dish_tofu;
        if (name.contains("回锅肉")) return R.drawable.dish_pork;
        if (name.contains("鱿鱼")) return R.drawable.dish_squid;
        if (name.contains("沙拉")) return R.drawable.dish_salad;
        if (name.contains("土豆丝")) return R.drawable.dish_potato;
        if (name.contains("橙汁")) return R.drawable.dish_juice;
        if (name.contains("芒果")) return R.drawable.dish_mango;
        if (name.contains("番茄蛋花汤")) return R.drawable.dish_soup;
        return R.drawable.food_placeholder;
    }

    private Dish createDish(String name, double price, int imageResId, int quantity) {
        Dish dish = new Dish();
        dish.setName(name);
        dish.setPrice(price);
        dish.setLocalImageResId(imageResId);
        dish.setQuantity(quantity);
        return dish;
    }

    private void displayOrderInfo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);

        binding.tvOrderNumber.setText(order.getOrderNumber());
        binding.tvOrderStatus.setText(order.getStatus());
        binding.tvOrderTime.setText(sdf.format(order.getCreateTime()));

        // 设置状态颜色
        int color;
        switch (order.getStatus()) {
            case "已完成": color = 0xFF4CAF50; break;
            case "配送中": color = 0xFFFF9800; break;
            case "待接单": color = 0xFF2196F3; break;
            default: color = 0xFF9E9E9E;
        }
        binding.tvOrderStatus.setTextColor(color);

        // 计算总价
        double total = 0;
        for (Dish dish : dishList) {
            total += dish.getPrice() * dish.getQuantity();
        }
        binding.tvTotalPrice.setText("¥" + String.format("%.2f", total));

        // 商家和骑手信息
        binding.tvMerchantName.setText(merchantName);
        binding.tvRiderName.setText(riderName);
        binding.tvRiderPhone.setText(riderPhone);
    }

    private void setupButtons() {
        // 联系商家
        binding.btnContactMerchant.setOnClickListener(v -> {
            showContactDialog("商家", merchantName, merchantPhone);
        });

        // 联系骑手
        binding.btnContactRider.setOnClickListener(v -> {
            showContactDialog("骑手", riderName, riderPhone);
        });

        // 取消订单（仅待接单状态可取消）
        if ("待接单".equals(order.getStatus())) {
            binding.btnCancelOrder.setVisibility(View.VISIBLE);
            binding.btnCancelOrder.setOnClickListener(v -> {
                new androidx.appcompat.app.AlertDialog.Builder(this)
                        .setTitle("取消订单")
                        .setMessage("确定要取消此订单吗？")
                        .setPositiveButton("确定取消", (dialog, which) -> {
                            order.setStatus("已取消");
                            Toast.makeText(this, "订单已取消", Toast.LENGTH_SHORT).show();
                            binding.tvOrderStatus.setText("已取消");
                            binding.tvOrderStatus.setTextColor(0xFF9E9E9E);
                            binding.btnCancelOrder.setVisibility(View.GONE);
                        })
                        .setNegativeButton("返回", null)
                        .show();
            });
        } else {
            binding.btnCancelOrder.setVisibility(View.GONE);
        }
    }

    private void showContactDialog(String type, String name, String phone) {
        String[] options = {"拨打电话", "发送短信"};

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("联系" + type + "：" + name)
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        // 拨打电话
                        Intent intent = new Intent(Intent.ACTION_DIAL);
                        intent.setData(Uri.parse("tel:" + phone));
                        startActivity(intent);
                    } else {
                        // 发送短信
                        Intent intent = new Intent(Intent.ACTION_SENDTO);
                        intent.setData(Uri.parse("smsto:" + phone));
                        startActivity(intent);
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    // ========== 订单详情适配器 ==========
    class OrderDetailAdapter extends RecyclerView.Adapter<OrderDetailAdapter.ViewHolder> {

        private List<Dish> items = new ArrayList<>();

        public void updateData(List<Dish> items) {
            this.items = items;
            notifyDataSetChanged();
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_order_detail_dish, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Dish dish = items.get(position);

            holder.tvName.setText(dish.getName());
            holder.tvPrice.setText("¥" + String.format("%.2f", dish.getPrice()));
            holder.tvQuantity.setText("x" + dish.getQuantity());

            if (dish.getLocalImageResId() != 0) {
                Glide.with(holder.ivImage.getContext())
                        .load(dish.getLocalImageResId())
                        .centerCrop()
                        .into(holder.ivImage);
            } else {
                Glide.with(holder.ivImage.getContext())
                        .load(R.drawable.food_placeholder)
                        .centerCrop()
                        .into(holder.ivImage);
            }
        }

        @Override
        public int getItemCount() { return items.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivImage;
            TextView tvName, tvPrice, tvQuantity;

            ViewHolder(View itemView) {
                super(itemView);
                ivImage = itemView.findViewById(R.id.ivDetailDishImage);
                tvName = itemView.findViewById(R.id.tvDetailDishName);
                tvPrice = itemView.findViewById(R.id.tvDetailDishPrice);
                tvQuantity = itemView.findViewById(R.id.tvDetailDishQuantity);
            }
        }
    }
}