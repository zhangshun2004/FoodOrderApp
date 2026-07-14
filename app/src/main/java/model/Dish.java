package com.example.foodorder.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "dishes")
public class Dish implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private long id;
    private String name;
    private String description;
    private double price;
    private String imageUrl;
    private String category;
    private boolean isRecommended;
    private boolean isSpecial;
    private double rating;
    private int salesCount;
    private int localImageResId;
    private int quantity;  // 用于购物车数量

    // 无参构造（Room 使用）
    public Dish() {}

    // 全参构造
    @Ignore
    public Dish(long id, String name, String description, double price, String imageUrl,
                String category, boolean isRecommended, boolean isSpecial,
                double rating, int salesCount, int localImageResId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.category = category;
        this.isRecommended = isRecommended;
        this.isSpecial = isSpecial;
        this.rating = rating;
        this.salesCount = salesCount;
        this.localImageResId = localImageResId;
    }

    // 兼容旧构造
    @Ignore
    public Dish(long id, String name, String description, double price, String imageUrl,
                String category, boolean isRecommended, boolean isSpecial,
                double rating, int salesCount) {
        this(id, name, description, price, imageUrl, category, isRecommended, isSpecial,
                rating, salesCount, 0);
    }

    // ====== Getter 和 Setter ======
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isRecommended() { return isRecommended; }
    public void setRecommended(boolean recommended) { isRecommended = recommended; }

    public boolean isSpecial() { return isSpecial; }
    public void setSpecial(boolean special) { isSpecial = special; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getSalesCount() { return salesCount; }
    public void setSalesCount(int salesCount) { this.salesCount = salesCount; }

    public int getLocalImageResId() { return localImageResId; }
    public void setLocalImageResId(int localImageResId) { this.localImageResId = localImageResId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}