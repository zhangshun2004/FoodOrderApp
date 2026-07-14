package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityMerchantSelectBinding;
import com.example.foodorder.model.Merchant;
import java.util.ArrayList;
import java.util.List;

public class MerchantSelectActivity extends AppCompatActivity {

    private ActivityMerchantSelectBinding binding;
    private MerchantAdapter adapter;
    private List<Merchant> merchantList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMerchantSelectBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        loadMerchants();

        adapter = new MerchantAdapter();
        binding.rvMerchants.setLayoutManager(new LinearLayoutManager(this));
        binding.rvMerchants.setAdapter(adapter);
        adapter.updateData(merchantList);
    }

    private void loadMerchants() {
        merchantList.clear();

        // ====== 使用菜品图片作为商家展示图 ======
        merchantList.add(new Merchant(1, "智慧餐厅（望京店）",
                "北京市朝阳区望京SOHO T1 2层", "010-88888888",
                "10:00 - 22:00", 4.8, 8, 20,
                "", R.drawable.dish_beef_noodle));

        merchantList.add(new Merchant(2, "川香阁（三里屯店）",
                "北京市朝阳区三里屯太古里南区3层", "010-66666666",
                "11:00 - 23:00", 4.6, 12, 15,
                "", R.drawable.dish_chicken));

        merchantList.add(new Merchant(3, "粤海轩（国贸店）",
                "北京市朝阳区国贸大厦3期B1层", "010-55555555",
                "10:30 - 21:30", 4.7, 5, 25,
                "", R.drawable.dish_fish));

        merchantList.add(new Merchant(4, "老街坊（后海店）",
                "北京市西城区后海北沿16号", "010-44444444",
                "09:00 - 22:00", 4.5, 3, 12,
                "", R.drawable.dish_salad));

        merchantList.add(new Merchant(5, "日料亭（王府井店）",
                "北京市东城区王府井大街88号", "010-33333333",
                "11:30 - 22:30", 4.9, 10, 18,
                "", R.drawable.dish_squid));

        merchantList.add(new Merchant(6, "火锅先生（西单店）",
                "北京市西城区西单大悦城5层", "010-22222222",
                "10:00 - 24:00", 4.4, 15, 30,
                "", R.drawable.dish_tofu));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    class MerchantAdapter extends RecyclerView.Adapter<MerchantAdapter.ViewHolder> {

        private List<Merchant> items = new ArrayList<>();

        public void updateData(List<Merchant> items) {
            this.items = items;
            notifyDataSetChanged();
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_merchant, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Merchant merchant = items.get(position);
            holder.tvName.setText(merchant.getName());
            holder.tvAddress.setText("📍 " + merchant.getAddress());
            holder.tvPhone.setText("📞 " + merchant.getPhone());
            holder.tvHours.setText("🕐 " + merchant.getBusinessHours());
            holder.tvQueueCount.setText("排队: " + merchant.getQueueCount() + "桌");
            holder.tvTableCount.setText("桌数: " + merchant.getTableCount() + "桌");
            holder.ratingBar.setRating((float) merchant.getRating());
            holder.tvRating.setText(String.format("%.1f", merchant.getRating()));

            // ====== 使用菜品图片 ======
            if (merchant.getDishImageResId() != 0) {
                // 使用本地菜品图片
                Glide.with(holder.ivImage.getContext())
                        .load(merchant.getDishImageResId())
                        .centerCrop()
                        .into(holder.ivImage);
            } else if (merchant.getImageUrl() != null && !merchant.getImageUrl().isEmpty()) {
                // 使用网络图片
                Glide.with(holder.ivImage.getContext())
                        .load(merchant.getImageUrl())
                        .centerCrop()
                        .into(holder.ivImage);
            } else {
                // 默认图片
                Glide.with(holder.ivImage.getContext())
                        .load(R.drawable.food_placeholder)
                        .centerCrop()
                        .into(holder.ivImage);
            }

            // 点击选择商家
            holder.btnSelect.setOnClickListener(v -> {
                Intent intent = new Intent(MerchantSelectActivity.this, ReservationActivity.class);
                intent.putExtra("merchant", merchant);
                startActivity(intent);
            });

            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(MerchantSelectActivity.this, ReservationActivity.class);
                intent.putExtra("merchant", merchant);
                startActivity(intent);
            });
        }

        @Override
        public int getItemCount() { return items.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivImage;
            TextView tvName, tvAddress, tvPhone, tvHours, tvQueueCount, tvTableCount, tvRating;
            RatingBar ratingBar;
            Button btnSelect;

            ViewHolder(View itemView) {
                super(itemView);
                ivImage = itemView.findViewById(R.id.ivMerchantImage);
                tvName = itemView.findViewById(R.id.tvMerchantName);
                tvAddress = itemView.findViewById(R.id.tvMerchantAddress);
                tvPhone = itemView.findViewById(R.id.tvMerchantPhone);
                tvHours = itemView.findViewById(R.id.tvMerchantHours);
                tvQueueCount = itemView.findViewById(R.id.tvMerchantQueueCount);
                tvTableCount = itemView.findViewById(R.id.tvMerchantTableCount);
                tvRating = itemView.findViewById(R.id.tvMerchantRating);
                ratingBar = itemView.findViewById(R.id.ratingBar);
                btnSelect = itemView.findViewById(R.id.btnSelectMerchant);
            }
        }
    }
}