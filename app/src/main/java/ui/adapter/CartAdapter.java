package com.example.foodorder.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ItemCartBinding;
import com.example.foodorder.model.CartItem;
import com.example.foodorder.model.Dish;
import java.util.ArrayList;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private List<CartItem> cartItems = new ArrayList<>();
    private OnCartActionListener listener;

    public interface OnCartActionListener {
        void onQuantityChanged(long dishId, int quantity);
        void onItemRemoved(long dishId);
    }

    public CartAdapter(OnCartActionListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCartBinding binding = ItemCartBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new CartViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public void updateData(List<CartItem> newItems) {
        this.cartItems = newItems != null ? newItems : new ArrayList<>();
        notifyDataSetChanged();
    }

    public class CartViewHolder extends RecyclerView.ViewHolder {
        private ItemCartBinding binding;

        public CartViewHolder(@NonNull ItemCartBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(CartItem item) {
            Dish dish = item.getDish();

            binding.tvDishName.setText(dish.getName());
            binding.tvDishPrice.setText(String.format("¥%.2f", dish.getPrice()));
            binding.tvQuantity.setText(String.valueOf(item.getQuantity()));

            // 加载图片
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

            // 增加数量
            binding.ivIncrease.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onQuantityChanged(dish.getId(), item.getQuantity() + 1);
                }
            });

            // 减少数量
            binding.ivDecrease.setOnClickListener(v -> {
                if (listener != null) {
                    if (item.getQuantity() <= 1) {
                        listener.onItemRemoved(dish.getId());
                    } else {
                        listener.onQuantityChanged(dish.getId(), item.getQuantity() - 1);
                    }
                }
            });
        }
    }
}