package com.example.foodorder.model;

import java.io.Serializable;

public class CartItem implements Serializable {  // ← 添加 Serializable

    private Dish dish;
    private int quantity;

    public CartItem(Dish dish) {
        this(dish, 1);
    }

    public CartItem(Dish dish, int quantity) {
        this.dish = dish;
        this.quantity = quantity;
    }

    public Dish getDish() { return dish; }
    public void setDish(Dish dish) { this.dish = dish; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() {
        return dish.getPrice() * quantity;
    }

    public String getFormattedTotalPrice() {
        return String.format("¥%.2f", getTotalPrice());
    }
}