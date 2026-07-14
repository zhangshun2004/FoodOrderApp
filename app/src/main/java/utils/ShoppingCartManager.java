package com.example.foodorder.utils;

import com.example.foodorder.model.CartItem;
import com.example.foodorder.model.Dish;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCartManager {

    private static ShoppingCartManager instance;
    private List<CartItem> cartItems = new ArrayList<>();
    private List<OnCartChangeListener> listeners = new ArrayList<>();

    private ShoppingCartManager() {}

    public static synchronized ShoppingCartManager getInstance() {
        if (instance == null) {
            instance = new ShoppingCartManager();
        }
        return instance;
    }

    public void addListener(OnCartChangeListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(OnCartChangeListener listener) {
        listeners.remove(listener);
    }

    public List<CartItem> getCartItems() {
        return new ArrayList<>(cartItems);
    }

    public int getItemCount() {
        int count = 0;
        for (CartItem item : cartItems) {
            count += item.getQuantity();
        }
        return count;
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void addToCart(Dish dish) {
        if (dish == null) return;

        // 用 id 判断是否已存在
        for (CartItem item : cartItems) {
            if (item.getDish().getId() == dish.getId()) {
                item.setQuantity(item.getQuantity() + dish.getQuantity());
                notifyChange();
                return;
            }
        }

        cartItems.add(new CartItem(dish));
        notifyChange();
    }

    public void addCartItem(CartItem item) {
        if (item == null) return;

        for (CartItem existing : cartItems) {
            if (existing.getDish().getId() == item.getDish().getId()) {
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                notifyChange();
                return;
            }
        }

        cartItems.add(item);
        notifyChange();
    }

    public void updateQuantity(long dishId, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getDish().getId() == dishId) {
                if (quantity <= 0) {
                    cartItems.remove(item);
                } else {
                    item.setQuantity(quantity);
                }
                notifyChange();
                return;
            }
        }
    }

    public void removeFromCart(long dishId) {
        CartItem toRemove = null;
        for (CartItem item : cartItems) {
            if (item.getDish().getId() == dishId) {
                toRemove = item;
                break;
            }
        }
        if (toRemove != null) {
            cartItems.remove(toRemove);
            notifyChange();
        }
    }

    public void clearCart() {
        cartItems.clear();
        notifyChange();
    }

    private void notifyChange() {
        for (OnCartChangeListener listener : listeners) {
            if (listener != null) {
                listener.onCartChanged();
            }
        }
    }

    public interface OnCartChangeListener {
        void onCartChanged();
    }
}