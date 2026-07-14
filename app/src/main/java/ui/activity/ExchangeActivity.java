package com.example.foodorder.ui.activity;

import android.content.SharedPreferences;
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
import com.example.foodorder.R;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.databinding.ActivityExchangeBinding;
import com.example.foodorder.model.User;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExchangeActivity extends AppCompatActivity {

    private ActivityExchangeBinding binding;
    private ExchangeAdapter adapter;
    private List<ExchangeItem> exchangeList = new ArrayList<>();
    private User currentUser;
    private int currentPoints = 0;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityExchangeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        loadCurrentUser();
        initExchangeItems();

        adapter = new ExchangeAdapter();
        binding.rvExchangeItems.setLayoutManager(new LinearLayoutManager(this));
        binding.rvExchangeItems.setAdapter(adapter);
        adapter.updateData(exchangeList);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 每次返回时刷新积分
        loadCurrentUser();
    }

    private void loadCurrentUser() {
        executor.execute(() -> {
            User user = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
            runOnUiThread(() -> {
                if (user != null) {
                    currentUser = user;
                    currentPoints = user.getPoints();
                    binding.tvCurrentPoints.setText("当前积分：" + currentPoints);
                    // 刷新适配器（更新按钮状态）
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        });
    }

    // ... 其他代码保持不变（initExchangeItems, exchangePoints, saveCouponToLocal等）

    private void initExchangeItems() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);

        Calendar cal1 = (Calendar) calendar.clone();
        cal1.add(Calendar.DAY_OF_YEAR, 30);
        String expire1 = sdf.format(cal1.getTime());

        Calendar cal2 = (Calendar) calendar.clone();
        cal2.add(Calendar.DAY_OF_YEAR, 15);
        String expire2 = sdf.format(cal2.getTime());

        Calendar cal3 = (Calendar) calendar.clone();
        cal3.add(Calendar.DAY_OF_YEAR, 20);
        String expire3 = sdf.format(cal3.getTime());

        Calendar cal4 = (Calendar) calendar.clone();
        cal4.add(Calendar.DAY_OF_YEAR, 45);
        String expire4 = sdf.format(cal4.getTime());

        Calendar cal5 = (Calendar) calendar.clone();
        cal5.add(Calendar.DAY_OF_YEAR, 60);
        String expire5 = sdf.format(cal5.getTime());

        exchangeList.clear();
        exchangeList.add(new ExchangeItem(R.drawable.ic_coupon, "满100减20", "满100元可用", expire1, 100, 20));
        exchangeList.add(new ExchangeItem(R.drawable.ic_coupon, "满50减10", "满50元可用", expire2, 50, 10));
        exchangeList.add(new ExchangeItem(R.drawable.ic_coupon, "全场9折", "无门槛，最高减50元", expire3, 80, 0));
        exchangeList.add(new ExchangeItem(R.drawable.ic_coupon, "满200减50", "满200元可用", expire4, 200, 50));
        exchangeList.add(new ExchangeItem(R.drawable.ic_coupon, "生日特惠", "满80元可用", expire5, 120, 25));
    }

    private void exchangePoints(ExchangeItem item) {
        if (currentUser == null) {
            Toast.makeText(this, "请先登录", Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentPoints < item.needPoints) {
            Toast.makeText(this, "积分不足！需要" + item.needPoints + "积分，当前只有" + currentPoints + "积分", Toast.LENGTH_LONG).show();
            return;
        }

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("确认兑换")
                .setMessage("确定要兑换「" + item.name + "」吗？\n\n需要积分：" + item.needPoints + "\n当前积分：" + currentPoints + "\n兑换后剩余：" + (currentPoints - item.needPoints))
                .setPositiveButton("确认兑换", (dialog, which) -> {
                    executor.execute(() -> {
                        // 扣除积分
                        AppDatabase.getInstance(this).userDao().addPoints(currentUser.getId(), -item.needPoints);
                        User updatedUser = AppDatabase.getInstance(this).userDao().getUserById(currentUser.getId());

                        runOnUiThread(() -> {
                            if (updatedUser != null) {
                                currentUser = updatedUser;
                                currentPoints = updatedUser.getPoints();
                                binding.tvCurrentPoints.setText("当前积分：" + currentPoints);

                                saveCouponToLocal(item);

                                Toast.makeText(this, "🎉 兑换成功！已获得「" + item.name + "」", Toast.LENGTH_LONG).show();

                                // 刷新适配器
                                adapter.notifyDataSetChanged();

                                // 通知 ProfileFragment 刷新（通过广播或接口）
                                // 这里简单处理，用户返回时会自动刷新
                            }
                        });
                    });
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void saveCouponToLocal(ExchangeItem item) {
        SharedPreferences prefs = getSharedPreferences("coupon_data", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        int count = prefs.getInt("coupon_count", 0);
        String key = "coupon_" + count;

        editor.putString(key + "_name", item.name);
        editor.putString(key + "_desc", item.desc);
        editor.putString(key + "_expire", item.expireDate);
        editor.putInt(key + "_discount", item.discount);
        editor.putLong(key + "_time", System.currentTimeMillis());
        editor.putInt("coupon_count", count + 1);
        editor.apply();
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

    static class ExchangeItem {
        int iconResId;
        String name;
        String desc;
        String expireDate;
        int needPoints;
        int discount;

        ExchangeItem(int iconResId, String name, String desc, String expireDate, int needPoints, int discount) {
            this.iconResId = iconResId;
            this.name = name;
            this.desc = desc;
            this.expireDate = expireDate;
            this.needPoints = needPoints;
            this.discount = discount;
        }
    }

    class ExchangeAdapter extends RecyclerView.Adapter<ExchangeAdapter.ViewHolder> {

        private List<ExchangeItem> items = new ArrayList<>();

        public void updateData(List<ExchangeItem> items) {
            this.items = items;
            notifyDataSetChanged();
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_exchange, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            ExchangeItem item = items.get(position);
            holder.tvName.setText(item.name);
            holder.tvDesc.setText(item.desc);
            holder.tvPoints.setText(item.needPoints + "积分");
            holder.tvExpire.setText("有效期至 " + item.expireDate);

            if (item.discount > 0) {
                holder.tvDiscount.setText("减¥" + item.discount);
            } else {
                holder.tvDiscount.setText("折扣券");
            }

            // 判断积分是否足够
            if (currentPoints >= item.needPoints) {
                holder.btnExchange.setEnabled(true);
                holder.btnExchange.setText("兑换");
                holder.btnExchange.setBackgroundColor(getResources().getColor(R.color.colorPrimary));
            } else {
                holder.btnExchange.setEnabled(false);
                holder.btnExchange.setText("积分不足");
                holder.btnExchange.setBackgroundColor(getResources().getColor(R.color.colorDivider));
            }

            holder.btnExchange.setOnClickListener(v -> {
                exchangePoints(item);
            });
        }

        @Override
        public int getItemCount() { return items.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivIcon;
            TextView tvName, tvDesc, tvPoints, tvExpire, tvDiscount;
            Button btnExchange;

            ViewHolder(View itemView) {
                super(itemView);
                ivIcon = itemView.findViewById(R.id.ivExchangeIcon);
                tvName = itemView.findViewById(R.id.tvExchangeName);
                tvDesc = itemView.findViewById(R.id.tvExchangeDesc);
                tvPoints = itemView.findViewById(R.id.tvExchangePoints);
                tvExpire = itemView.findViewById(R.id.tvExchangeExpire);
                tvDiscount = itemView.findViewById(R.id.tvExchangeDiscount);
                btnExchange = itemView.findViewById(R.id.btnExchange);
            }
        }
    }
}