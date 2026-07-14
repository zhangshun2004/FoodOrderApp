package com.example.foodorder.ui.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ItemDishBinding;
import com.example.foodorder.model.Dish;
import com.example.foodorder.ui.activity.DishDetailActivity;
import java.util.ArrayList;
import java.util.List;

public class DishAdapter extends RecyclerView.Adapter<DishAdapter.DishViewHolder> {

    private List<Dish> dishes = new ArrayList<>();
    private OnAddToCartListener listener;

    public interface OnAddToCartListener {
        void onAddToCart(Dish dish);
    }

    public DishAdapter(OnAddToCartListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public DishViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDishBinding binding = ItemDishBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new DishViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DishViewHolder holder, int position) {
        Dish dish = dishes.get(position);
        holder.bind(dish);
    }

    @Override
    public int getItemCount() {
        return dishes.size();
    }

    public void updateData(List<Dish> newDishes) {
        this.dishes = newDishes != null ? newDishes : new ArrayList<>();
        notifyDataSetChanged();
    }

    public class DishViewHolder extends RecyclerView.ViewHolder {
        private ItemDishBinding binding;

        public DishViewHolder(@NonNull ItemDishBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Dish dish) {
            binding.tvDishName.setText(dish.getName());
            binding.tvDishDesc.setText(dish.getDescription());
            binding.tvDishPrice.setText(String.format("¥%.2f", dish.getPrice()));

            if (dish.getLocalImageResId() != 0) {
                Glide.with(binding.ivDishImage.getContext())
                        .load(dish.getLocalImageResId())
                        .centerCrop()
                        .into(binding.ivDishImage);
            } else {
                Glide.with(binding.ivDishImage.getContext())
                        .load(dish.getImageUrl())
                        .placeholder(R.drawable.food_placeholder)
                        .error(R.drawable.food_placeholder)
                        .centerCrop()
                        .into(binding.ivDishImage);
            }

            // ====== 点击菜品跳转到详情页 ======
            binding.getRoot().setOnClickListener(v -> {
                Context context = binding.getRoot().getContext();
                Intent intent = new Intent(context, DishDetailActivity.class);
                intent.putExtra("dish", dish);
                context.startActivity(intent);
            });

            // 添加购物车按钮（直接添加，不跳转）
            binding.ivAddToCart.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onAddToCart(dish);
                }
            });
        }
    }
}