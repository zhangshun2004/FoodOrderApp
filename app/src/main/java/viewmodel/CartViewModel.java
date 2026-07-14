package com.example.foodorder.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.foodorder.model.CartItem;
import com.example.foodorder.model.Dish;
import java.util.ArrayList;
import java.util.List;

public class CartViewModel extends ViewModel {

    private MutableLiveData<List<CartItem>> cartItems = new MutableLiveData<>(new ArrayList<>());
    private MutableLiveData<String> totalPrice = new MutableLiveData<>("合计：¥0.00");
    private MutableLiveData<Integer> itemCount = new MutableLiveData<>(0);
    private MutableLiveData<Boolean> isEmpty = new MutableLiveData<>(true);

    public LiveData<List<CartItem>> getCartItems() { return cartItems; }
    public LiveData<String> getTotalPrice() { return totalPrice; }
    public LiveData<Integer> getItemCount() { return itemCount; }
    public LiveData<Boolean> getIsEmpty() { return isEmpty; }

    public void addToCart(Dish dish) {
        List<CartItem> currentItems = cartItems.getValue();
        if (currentItems == null) currentItems = new ArrayList<>();

        CartItem existingItem = null;
        for (CartItem item : currentItems) {
            if (item.getDish().getId() == dish.getId()) {
                existingItem = item;
                break;
            }
        }

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + 1);
        } else {
            currentItems.add(new CartItem(dish));
        }

        cartItems.setValue(currentItems);
        updateSummary();
    }

    public void removeFromCart(long dishId) {
        List<CartItem> currentItems = cartItems.getValue();
        if (currentItems == null) return;

        CartItem toRemove = null;
        for (CartItem item : currentItems) {
            if (item.getDish().getId() == dishId) {
                toRemove = item;
                break;
            }
        }
        if (toRemove != null) {
            currentItems.remove(toRemove);
            cartItems.setValue(currentItems);
            updateSummary();
        }
    }

    public void updateQuantity(long dishId, int quantity) {
        List<CartItem> currentItems = cartItems.getValue();
        if (currentItems == null) return;

        CartItem item = null;
        for (CartItem ci : currentItems) {
            if (ci.getDish().getId() == dishId) {
                item = ci;
                break;
            }
        }

        if (item != null) {
            if (quantity <= 0) {
                currentItems.remove(item);
            } else {
                item.setQuantity(quantity);
            }
            cartItems.setValue(currentItems);
            updateSummary();
        }
    }

    public void clearCart() {
        cartItems.setValue(new ArrayList<>());
        updateSummary();
    }

    public double getTotalAmount() {
        List<CartItem> items = cartItems.getValue();
        if (items == null) return 0.0;
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    private void updateSummary() {
        List<CartItem> items = cartItems.getValue();
        if (items == null) items = new ArrayList<>();

        double total = 0;
        int count = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
            count += item.getQuantity();
        }
        totalPrice.setValue(String.format("合计：¥%.2f", total));
        itemCount.setValue(count);
        isEmpty.setValue(items.isEmpty());
    }
}