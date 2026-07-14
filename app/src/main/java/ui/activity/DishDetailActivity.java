package com.example.foodorder.ui.activity;

import android.os.Bundle;
import android.view.View;  // ← 添加这一行
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.example.foodorder.R;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.databinding.ActivityDishDetailBinding;
import com.example.foodorder.model.Dish;
import com.example.foodorder.model.Order;
import com.example.foodorder.model.User;
import com.example.foodorder.viewmodel.MenuViewModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DishDetailActivity extends AppCompatActivity {

    private ActivityDishDetailBinding binding;
    private MenuViewModel viewModel;
    private Dish dish;
    private int quantity = 1;
    private String selectedSpicy = "微辣";
    private String remark = "";
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    private String[] toppings = {"加蛋 +2元", "加肉 +5元", "加蔬菜 +3元", "加芝士 +4元", "加香菜 免费"};
    private double[] toppingPrices = {2.0, 5.0, 3.0, 4.0, 0.0};
    private boolean[] toppingChecked = new boolean[5];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDishDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        viewModel = new ViewModelProvider(this).get(MenuViewModel.class);

        dish = (Dish) getIntent().getSerializableExtra("dish");
        if (dish == null) {
            Toast.makeText(this, "菜品信息错误", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        displayDishInfo();
        setupSpicySelector();
        setupToppings();
        setupQuantitySelector();
        setupRemark();

        binding.btnAddToCart.setOnClickListener(v -> addToCart());
        binding.btnBuyNow.setOnClickListener(v -> buyNow());
    }

    private void displayDishInfo() {
        binding.tvDishName.setText(dish.getName());
        binding.tvDishDesc.setText(dish.getDescription());
        binding.tvDishPrice.setText(String.format("¥%.2f", dish.getPrice()));
        binding.tvDishRating.setText("⭐ " + dish.getRating() + " 分");
        binding.tvDishSales.setText("已售 " + dish.getSalesCount() + " 份");

        if (dish.getLocalImageResId() != 0) {
            Glide.with(binding.ivDishImage.getContext())
                    .load(dish.getLocalImageResId())
                    .centerCrop()
                    .into(binding.ivDishImage);
        } else {
            Glide.with(binding.ivDishImage.getContext())
                    .load(dish.getImageUrl())
                    .placeholder(R.drawable.food_placeholder)
                    .centerCrop()
                    .into(binding.ivDishImage);
        }

        updateTotalPrice();
    }

    private void setupSpicySelector() {
        binding.rgSpicy.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbNoSpicy) {
                selectedSpicy = "不辣";
            } else if (checkedId == R.id.rbMildSpicy) {
                selectedSpicy = "微辣";
            } else if (checkedId == R.id.rbMediumSpicy) {
                selectedSpicy = "中辣";
            } else if (checkedId == R.id.rbHotSpicy) {
                selectedSpicy = "重辣";
            } else if (checkedId == R.id.rbExtraHot) {
                selectedSpicy = "特辣";
            }
            updateTotalPrice();
        });
    }

    private void setupToppings() {
        binding.llToppings.removeAllViews();
        for (int i = 0; i < toppings.length; i++) {
            final int index = i;
            View itemView = getLayoutInflater().inflate(R.layout.item_topping, null);
            CheckBox checkBox = itemView.findViewById(R.id.cbTopping);
            TextView tvName = itemView.findViewById(R.id.tvToppingName);
            TextView tvPrice = itemView.findViewById(R.id.tvToppingPrice);

            tvName.setText(toppings[i]);
            tvPrice.setText("+" + (toppingPrices[i] > 0 ? "¥" + String.format("%.2f", toppingPrices[i]) : "免费"));

            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                toppingChecked[index] = isChecked;
                updateTotalPrice();
            });

            binding.llToppings.addView(itemView);
        }
    }

    private void setupQuantitySelector() {
        binding.tvQuantity.setText(String.valueOf(quantity));

        binding.btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                binding.tvQuantity.setText(String.valueOf(quantity));
                updateTotalPrice();
            } else {
                Toast.makeText(this, "数量不能少于1", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnPlus.setOnClickListener(v -> {
            if (quantity < 99) {
                quantity++;
                binding.tvQuantity.setText(String.valueOf(quantity));
                updateTotalPrice();
            } else {
                Toast.makeText(this, "数量不能超过99", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupRemark() {
        binding.etRemark.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(android.text.Editable s) {
                remark = s.toString();
            }
        });
    }

    private void updateTotalPrice() {
        double price = dish.getPrice();
        for (int i = 0; i < toppingChecked.length; i++) {
            if (toppingChecked[i]) {
                price += toppingPrices[i];
            }
        }
        double total = price * quantity;
        binding.tvTotalPrice.setText(String.format("¥%.2f", total));
    }

    // ====== 加入购物车 ======
    private void addToCart() {
        Dish customDish = createCustomDish();

        // 添加到 ViewModel（会自动同步到单例并刷新UI）
        viewModel.addToCart(customDish);

        String msg = "✅ 已加入购物车：" + dish.getName() + " x" + quantity;
        if (!selectedSpicy.equals("微辣")) {
            msg += "，" + selectedSpicy;
        }
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }

    // ====== 立即下单 ======
    private void buyNow() {
        Dish customDish = createCustomDish();
        viewModel.addToCart(customDish);

        String orderNumber = "ORDER" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINA).format(new Date())
                + new Random().nextInt(1000);

        StringBuilder itemsDesc = new StringBuilder();
        itemsDesc.append(dish.getName()).append(" x").append(quantity);

        if (!selectedSpicy.equals("微辣")) {
            itemsDesc.append("（").append(selectedSpicy);
        }
        boolean hasTopping = false;
        for (int i = 0; i < toppingChecked.length; i++) {
            if (toppingChecked[i]) {
                if (!hasTopping) {
                    if (!selectedSpicy.equals("微辣")) {
                        itemsDesc.append("，");
                    } else {
                        itemsDesc.append("（");
                    }
                    hasTopping = true;
                }
                itemsDesc.append(toppings[i].replace(" +" + (toppingPrices[i] > 0 ? "¥" : "") +
                        (toppingPrices[i] > 0 ? String.format("%.2f", toppingPrices[i]) : "免费"), ""));
                itemsDesc.append(" ");
            }
        }
        if (!remark.isEmpty()) {
            if (hasTopping || !selectedSpicy.equals("微辣")) {
                itemsDesc.append("，备注：").append(remark);
            } else {
                itemsDesc.append("（备注：").append(remark);
            }
        }
        if (!selectedSpicy.equals("微辣") || hasTopping || !remark.isEmpty()) {
            itemsDesc.append("）");
        }

        final double finalPrice = calculateFinalPrice();

        String orderInfo = "订单号：" + orderNumber + "\n\n"
                + "商品：" + itemsDesc.toString() + "\n\n"
                + "数量：" + quantity + "\n"
                + "实付：¥" + String.format("%.2f", finalPrice);

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("确认订单")
                .setMessage(orderInfo)
                .setPositiveButton("确认支付", (dialog, which) -> {
                    saveOrderToDatabase(orderNumber, itemsDesc.toString(), finalPrice);
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private double calculateFinalPrice() {
        double price = dish.getPrice();
        for (int i = 0; i < toppingChecked.length; i++) {
            if (toppingChecked[i]) {
                price += toppingPrices[i];
            }
        }
        return price * quantity;
    }

    private void saveOrderToDatabase(String orderNumber, String itemsDesc, double finalPrice) {
        binding.btnBuyNow.setEnabled(false);
        binding.btnBuyNow.setText("提交中...");

        executor.execute(() -> {
            try {
                User user = AppDatabase.getInstance(DishDetailActivity.this).userDao().getCurrentLoggedInUser();
                if (user == null) {
                    runOnUiThread(() -> {
                        Toast.makeText(DishDetailActivity.this, "请先登录", Toast.LENGTH_SHORT).show();
                        binding.btnBuyNow.setEnabled(true);
                        binding.btnBuyNow.setText("立即下单");
                    });
                    return;
                }

                Order order = new Order();
                order.setOrderNumber(orderNumber);
                order.setUserId(user.getId());
                order.setItems(itemsDesc);
                order.setTotalAmount(finalPrice);
                order.setStatus("待接单");
                order.setAddress(user.getAddress() != null ? user.getAddress() : "默认地址");
                order.setCreateTime(new Date());
                order.setUpdateTime(new Date());

                long orderId = AppDatabase.getInstance(DishDetailActivity.this).orderDao().insertOrder(order);

                runOnUiThread(() -> {
                    binding.btnBuyNow.setEnabled(true);
                    binding.btnBuyNow.setText("立即下单");

                    if (orderId > 0) {
                        Toast.makeText(DishDetailActivity.this, "🎉 订单已提交！\n订单号：" + orderNumber, Toast.LENGTH_LONG).show();
                        setResult(RESULT_OK);
                        finish();
                    } else {
                        Toast.makeText(DishDetailActivity.this, "订单提交失败，请重试", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> {
                    binding.btnBuyNow.setEnabled(true);
                    binding.btnBuyNow.setText("立即下单");
                    Toast.makeText(DishDetailActivity.this, "订单提交失败：" + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private Dish createCustomDish() {
        StringBuilder customInfo = new StringBuilder();
        if (!selectedSpicy.equals("微辣")) {
            customInfo.append("辣度：").append(selectedSpicy);
        }

        boolean hasTopping = false;
        for (int i = 0; i < toppingChecked.length; i++) {
            if (toppingChecked[i]) {
                if (!hasTopping) {
                    if (customInfo.length() > 0) customInfo.append("，");
                    customInfo.append("配料：");
                    hasTopping = true;
                }
                customInfo.append(toppings[i].replace(" +" + (toppingPrices[i] > 0 ? "¥" : "") +
                        (toppingPrices[i] > 0 ? String.format("%.2f", toppingPrices[i]) : "免费"), ""));
                customInfo.append(" ");
            }
        }

        if (!remark.isEmpty()) {
            if (customInfo.length() > 0) customInfo.append("，");
            customInfo.append("备注：").append(remark);
        }

        double finalPrice = dish.getPrice();
        for (int i = 0; i < toppingChecked.length; i++) {
            if (toppingChecked[i]) {
                finalPrice += toppingPrices[i];
            }
        }

        Dish customDish = new Dish();
        customDish.setId(dish.getId());
        customDish.setName(dish.getName() + (customInfo.length() > 0 ? "（" + customInfo.toString() + "）" : ""));
        customDish.setDescription(dish.getDescription());
        customDish.setPrice(finalPrice);
        customDish.setImageUrl(dish.getImageUrl());
        customDish.setLocalImageResId(dish.getLocalImageResId());
        customDish.setCategory(dish.getCategory());
        customDish.setRecommended(dish.isRecommended());
        customDish.setSpecial(dish.isSpecial());
        customDish.setRating(dish.getRating());
        customDish.setSalesCount(dish.getSalesCount());
        customDish.setQuantity(quantity);

        return customDish;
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