package com.example.foodorder.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "users")
public class User implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private long id;
    private String name;
    private String phone;
    private String password;
    private String avatar;
    private int points;
    private String level;
    private String address;
    private Date createTime;
    private boolean isLoggedIn;
    private long lastCheckInTime;  // 上次签到时间
    private String levelHistory;   // 等级晋升历史（JSON格式）

    public User() {}

    // Getter 和 Setter
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public boolean isLoggedIn() { return isLoggedIn; }
    public void setLoggedIn(boolean loggedIn) { isLoggedIn = loggedIn; }

    public long getLastCheckInTime() { return lastCheckInTime; }
    public void setLastCheckInTime(long lastCheckInTime) { this.lastCheckInTime = lastCheckInTime; }

    public String getLevelHistory() { return levelHistory; }
    public void setLevelHistory(String levelHistory) { this.levelHistory = levelHistory; }
}