package com.example.foodorder.ui.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.foodorder.R;
import com.example.foodorder.model.Dish;
import com.example.foodorder.ui.activity.DishDetailActivity;
import java.util.ArrayList;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

    private List<Dish> dishes = new ArrayList<>();
    private OnBannerClickListener listener;

    public interface OnBannerClickListener {
        void onBannerClick(Dish dish);
    }

    public BannerAdapter(OnBannerClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        Dish dish = dishes.get(position);
        holder.bind(dish);
    }

    @Override
    public int getItemCount() {
        return dishes.size();
    }

    public void updateData(List<Dish> dishes) {
        this.dishes = dishes != null ? dishes : new ArrayList<>();
        notifyDataSetChanged();
    }

    public class BannerViewHolder extends RecyclerView.ViewHolder {
        ImageView ivBannerImage;
        TextView tvBannerName, tvBannerDesc, tvBannerPrice;

        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            ivBannerImage = itemView.findViewById(R.id.ivBannerImage);
            tvBannerName = itemView.findViewById(R.id.tvBannerName);
            tvBannerDesc = itemView.findViewById(R.id.tvBannerDesc);
            tvBannerPrice = itemView.findViewById(R.id.tvBannerPrice);

            // ====== 点击轮播图跳转到详情页 ======
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && position < dishes.size()) {
                    Dish dish = dishes.get(position);
                    Context context = itemView.getContext();
                    Intent intent = new Intent(context, DishDetailActivity.class);
                    intent.putExtra("dish", dish);
                    context.startActivity(intent);
                }
            });
        }

        public void bind(Dish dish) {
            tvBannerName.setText("🔥 " + dish.getName());
            tvBannerDesc.setText(dish.getDescription());
            tvBannerPrice.setText(String.format("¥%.2f", dish.getPrice()));

            if (dish.getLocalImageResId() != 0) {
                Glide.with(ivBannerImage.getContext())
                        .load(dish.getLocalImageResId())
                        .centerCrop()
                        .into(ivBannerImage);
            } else {
                Glide.with(ivBannerImage.getContext())
                        .load(dish.getImageUrl())
                        .placeholder(R.drawable.food_placeholder)
                        .centerCrop()
                        .into(ivBannerImage);
            }
        }
    }
}