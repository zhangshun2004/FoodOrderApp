package com.example.foodorder.model;

import java.io.Serializable;

public class Merchant implements Serializable {
    private long id;
    private String name;
    private String address;
    private String phone;
    private String businessHours;
    private double rating;
    private int queueCount;
    private int tableCount;
    private String imageUrl;

    // ====== 新增：菜品图片资源ID（用于显示菜品照片） ======
    private int dishImageResId;

    public Merchant() {}

    public Merchant(long id, String name, String address, String phone,
                    String businessHours, double rating, int queueCount,
                    int tableCount, String imageUrl, int dishImageResId) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.businessHours = businessHours;
        this.rating = rating;
        this.queueCount = queueCount;
        this.tableCount = tableCount;
        this.imageUrl = imageUrl;
        this.dishImageResId = dishImageResId;
    }

    // Getter 和 Setter
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getBusinessHours() { return businessHours; }
    public void setBusinessHours(String businessHours) { this.businessHours = businessHours; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getQueueCount() { return queueCount; }
    public void setQueueCount(int queueCount) { this.queueCount = queueCount; }

    public int getTableCount() { return tableCount; }
    public void setTableCount(int tableCount) { this.tableCount = tableCount; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public int getDishImageResId() { return dishImageResId; }
    public void setDishImageResId(int dishImageResId) { this.dishImageResId = dishImageResId; }
}