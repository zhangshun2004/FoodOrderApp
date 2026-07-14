package com.example.foodorder.ui.activity;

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
import com.example.foodorder.databinding.ActivityCouponBinding;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class CouponActivity extends AppCompatActivity {

    private ActivityCouponBinding binding;
    private CouponAdapter adapter;
    private List<CouponItem> allCoupons = new ArrayList<>();
    private List<CouponItem> filteredCoupons = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCouponBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 模拟数据
        allCoupons.add(new CouponItem("满100减20", "满100元可用", "2024-12-31", "可用"));
        allCoupons.add(new CouponItem("满50减10", "满50元可用", "2024-11-30", "可用"));
        allCoupons.add(new CouponItem("新用户专享", "首单立减15元", "2024-10-15", "可用"));
        allCoupons.add(new CouponItem("生日特惠", "生日当天8折", "2024-09-01", "已用"));
        allCoupons.add(new CouponItem("周年庆优惠", "满200减50", "2024-06-01", "过期"));

        adapter = new CouponAdapter();
        binding.rvCoupons.setLayoutManager(new LinearLayoutManager(this));
        binding.rvCoupons.setAdapter(adapter);
        filterCoupons("可用");

        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                String status = tab.getText().toString();
                filterCoupons(status);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void filterCoupons(String status) {
        filteredCoupons.clear();
        for (CouponItem item : allCoupons) {
            if (item.status.equals(status)) {
                filteredCoupons.add(item);
            }
        }
        adapter.updateData(filteredCoupons);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    static class CouponItem {
        String title, desc, expire, status;
        CouponItem(String title, String desc, String expire, String status) {
            this.title = title; this.desc = desc; this.expire = expire; this.status = status;
        }
    }

    class CouponAdapter extends RecyclerView.Adapter<CouponAdapter.CouponViewHolder> {
        private List<CouponItem> items = new ArrayList<>();

        public void updateData(List<CouponItem> items) {
            this.items = items;
            notifyDataSetChanged();
        }

        @Override
        public CouponViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_coupon, parent, false);
            return new CouponViewHolder(view);
        }

        @Override
        public void onBindViewHolder(CouponViewHolder holder, int position) {
            CouponItem item = items.get(position);
            holder.tvTitle.setText(item.title);
            holder.tvDesc.setText(item.desc);
            holder.tvExpire.setText("有效期至 " + item.expire);
            holder.itemView.setOnClickListener(v -> {
                if ("可用".equals(item.status)) {
                    Toast.makeText(CouponActivity.this, "已领取优惠券：" + item.title, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(CouponActivity.this, "该优惠券" + item.status, Toast.LENGTH_SHORT).show();
                }
            });
        }

        @Override
        public int getItemCount() { return items.size(); }

        class CouponViewHolder extends RecyclerView.ViewHolder {
            TextView tvTitle, tvDesc, tvExpire;
            CouponViewHolder(View itemView) {
                super(itemView);
                tvTitle = itemView.findViewById(R.id.tvCouponTitle);
                tvDesc = itemView.findViewById(R.id.tvCouponDesc);
                tvExpire = itemView.findViewById(R.id.tvCouponExpire);
            }
        }
    }
}