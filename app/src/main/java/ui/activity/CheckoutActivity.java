package com.example.foodorder.ui.activity;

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
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.databinding.ActivityCheckoutBinding;
import com.example.foodorder.model.CartItem;
import com.example.foodorder.model.Dish;
import com.example.foodorder.model.Order;
import com.example.foodorder.model.User;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CheckoutActivity extends AppCompatActivity {

    private ActivityCheckoutBinding binding;
    private CheckoutAdapter adapter;
    private List<CartItem> cartItems = new ArrayList<>();
    private double totalPrice = 0;
    private double discountPrice = 0;
    private double finalPrice = 0;
    private String selectedCoupon = "";
    private long currentUserId = -1;

    private List<CouponInfo> couponList = new ArrayList<>();
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCheckoutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 获取购物车数据
        cartItems = (List<CartItem>) getIntent().getSerializableExtra("cart_items");
        totalPrice = getIntent().getDoubleExtra("total_price", 0);

        if (cartItems == null || cartItems.isEmpty()) {
            Toast.makeText(this, "购物车为空", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 获取当前用户ID
        loadCurrentUser();

        // 初始化优惠券
        initCoupons();

        // 设置适配器
        adapter = new CheckoutAdapter();
        binding.rvCheckoutItems.setLayoutManager(new LinearLayoutManager(this));
        binding.rvCheckoutItems.setAdapter(adapter);
        adapter.updateData(cartItems);

        // 显示价格
        updatePriceDisplay();

        // 选择优惠券
        binding.btnSelectCoupon.setOnClickListener(v -> showCouponDialog());

        // 提交订单
        binding.btnSubmitOrder.setOnClickListener(v -> submitOrder());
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

    private void initCoupons() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);

        Calendar cal1 = (Calendar) calendar.clone();
        cal1.add(Calendar.DAY_OF_YEAR, 30);
        String expire1 = sdf.format(cal1.getTime());

        Calendar cal2 = (Calendar) calendar.clone();
        cal2.add(Calendar.DAY_OF_YEAR, 15);
        String expire2 = sdf.format(cal2.getTime());

        Calendar cal3 = (Calendar) calendar.clone();
        cal3.add(Calendar.DAY_OF_YEAR, 7);
        String expire3 = sdf.format(cal3.getTime());

        Calendar cal4 = (Calendar) calendar.clone();
        cal4.add(Calendar.DAY_OF_YEAR, 60);
        String expire4 = sdf.format(cal4.getTime());

        Calendar cal5 = (Calendar) calendar.clone();
        cal5.add(Calendar.DAY_OF_YEAR, 45);
        String expire5 = sdf.format(cal5.getTime());

        couponList.clear();
        couponList.add(new CouponInfo("满100减20", 100, 20, expire1));
        couponList.add(new CouponInfo("满50减10", 50, 10, expire2));
        couponList.add(new CouponInfo("新用户专享", 0, 15, expire3));
        couponList.add(new CouponInfo("生日特惠", 80, 25, expire4));
        couponList.add(new CouponInfo("满200减50", 200, 50, expire5));
    }

    private void updatePriceDisplay() {
        binding.tvTotalPrice.setText(String.format("¥%.2f", totalPrice));
        double finalPrice = totalPrice - discountPrice;
        if (finalPrice < 0) finalPrice = 0;
        binding.tvFinalPrice.setText(String.format("¥%.2f", finalPrice));
        binding.tvDiscountPrice.setText(String.format("%.2f", discountPrice));
        this.finalPrice = finalPrice;
    }

    private void showCouponDialog() {
        String[] couponNames = new String[couponList.size()];
        for (int i = 0; i < couponList.size(); i++) {
            CouponInfo coupon = couponList.get(i);
            String status;
            if (coupon.minAmount > 0 && totalPrice < coupon.minAmount) {
                status = "❌ 未达门槛(需¥" + coupon.minAmount + ")";
            } else {
                status = "✅ 可用";
            }
            couponNames[i] = coupon.name + " 减¥" + coupon.discount + " " + status;
        }

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("选择优惠券")
                .setItems(couponNames, (dialog, which) -> {
                    CouponInfo selected = couponList.get(which);
                    if (selected.minAmount > 0 && totalPrice < selected.minAmount) {
                        Toast.makeText(this, "订单金额未达到使用门槛（需满¥" + selected.minAmount + "）", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    selectedCoupon = selected.name;
                    discountPrice = selected.discount;
                    binding.tvCouponInfo.setVisibility(View.VISIBLE);
                    binding.tvCouponInfo.setText("已使用：" + selected.name + " - ¥" + selected.discount);
                    binding.btnSelectCoupon.setText("已选优惠券");
                    updatePriceDisplay();
                    Toast.makeText(this, "已使用优惠券：" + selected.name, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void submitOrder() {
        if (currentUserId <= 0) {
            Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
            return;
        }

        // 生成订单号
        String orderNumber = "ORDER" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINA).format(new Date())
                + new Random().nextInt(1000);

        // 构建商品描述
        StringBuilder itemsDesc = new StringBuilder();
        for (CartItem item : cartItems) {
            itemsDesc.append(item.getDish().getName())
                    .append(" x").append(item.getQuantity())
                    .append("，");
        }
        if (itemsDesc.length() > 2) {
            itemsDesc.delete(itemsDesc.length() - 1, itemsDesc.length());
        }

        // 显示订单确认对话框
        String orderInfo = "订单号：" + orderNumber + "\n\n"
                + "商品：" + itemsDesc.toString() + "\n\n"
                + "原价：¥" + String.format("%.2f", totalPrice) + "\n"
                + "优惠：-¥" + String.format("%.2f", discountPrice) + "\n"
                + "────────────────\n"
                + "实付：¥" + String.format("%.2f", finalPrice) + "\n\n"
                + (selectedCoupon.isEmpty() ? "未使用优惠券" : "使用优惠券：" + selectedCoupon);

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("确认订单")
                .setMessage(orderInfo)
                .setPositiveButton("确认支付", (dialog, which) -> {
                    saveOrderToDatabase(orderNumber, itemsDesc.toString());
                })
                .setNegativeButton("取消", null)
                .show();
    }

    // ====== 保存订单到数据库 ======
    private void saveOrderToDatabase(String orderNumber, String itemsDesc) {
        binding.btnSubmitOrder.setEnabled(false);
        binding.btnSubmitOrder.setText("提交中...");

        executor.execute(() -> {
            try {
                // 获取当前用户信息
                User user = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
                if (user == null) {
                    runOnUiThread(() -> {
                        Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
                        binding.btnSubmitOrder.setEnabled(true);
                        binding.btnSubmitOrder.setText("提交订单");
                    });
                    return;
                }

                // 创建订单对象
                Order order = new Order();
                order.setOrderNumber(orderNumber);
                order.setUserId(user.getId());
                order.setItems(itemsDesc);
                order.setTotalAmount(finalPrice);
                order.setStatus("待接单");
                order.setAddress(user.getAddress() != null ? user.getAddress() : "默认地址");
                order.setCreateTime(new Date());
                order.setUpdateTime(new Date());

                // 插入订单到数据库
                long orderId = AppDatabase.getInstance(this).orderDao().insertOrder(order);

                runOnUiThread(() -> {
                    binding.btnSubmitOrder.setEnabled(true);
                    binding.btnSubmitOrder.setText("提交订单");

                    if (orderId > 0) {
                        Toast.makeText(this, "🎉 订单已提交！\n订单号：" + orderNumber, Toast.LENGTH_LONG).show();
                        setResult(RESULT_OK);
                        finish();
                    } else {
                        Toast.makeText(this, "订单提交失败，请重试", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    binding.btnSubmitOrder.setEnabled(true);
                    binding.btnSubmitOrder.setText("提交订单");
                    Toast.makeText(this, "订单提交失败：" + e.getMessage(), Toast.LENGTH_SHORT).show();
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

    // ========== 优惠券实体类 ==========
    static class CouponInfo {
        String name;
        double minAmount;
        double discount;
        String expireDate;

        CouponInfo(String name, double minAmount, double discount, String expireDate) {
            this.name = name;
            this.minAmount = minAmount;
            this.discount = discount;
            this.expireDate = expireDate;
        }
    }

    // ========== 结算适配器 ==========
    class CheckoutAdapter extends RecyclerView.Adapter<CheckoutAdapter.ViewHolder> {

        private List<CartItem> items = new ArrayList<>();

        public void updateData(List<CartItem> items) {
            this.items = items;
            notifyDataSetChanged();
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_checkout, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            CartItem item = items.get(position);
            Dish dish = item.getDish();

            holder.tvName.setText(dish.getName());
            holder.tvPrice.setText(String.format("¥%.2f", dish.getPrice()));
            holder.tvQuantity.setText("x" + item.getQuantity());

            if (dish.getLocalImageResId() != 0) {
                Glide.with(holder.ivImage.getContext())
                        .load(dish.getLocalImageResId())
                        .centerCrop()
                        .into(holder.ivImage);
            } else {
                Glide.with(holder.ivImage.getContext())
                        .load(dish.getImageUrl())
                        .placeholder(R.drawable.food_placeholder)
                        .centerCrop()
                        .into(holder.ivImage);
            }
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivImage;
            TextView tvName, tvPrice, tvQuantity;

            ViewHolder(View itemView) {
                super(itemView);
                ivImage = itemView.findViewById(R.id.ivCheckoutImage);
                tvName = itemView.findViewById(R.id.tvCheckoutName);
                tvPrice = itemView.findViewById(R.id.tvCheckoutPrice);
                tvQuantity = itemView.findViewById(R.id.tvCheckoutQuantity);
            }
        }
    }
}