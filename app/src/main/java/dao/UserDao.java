package com.example.foodorder.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.foodorder.model.User;

@Dao
public interface UserDao {

    @Query("SELECT * FROM users WHERE id = :userId")
    User getUserById(long userId);

    @Query("SELECT * FROM users WHERE phone = :phone")
    User getUserByPhone(String phone);

    @Query("SELECT * FROM users WHERE phone = :phone AND password = :password")
    User login(String phone, String password);

    @Query("SELECT COUNT(*) FROM users WHERE phone = :phone")
    int checkPhoneExists(String phone);

    @Query("UPDATE users SET password = :newPassword WHERE phone = :phone")
    void updatePassword(String phone, String newPassword);

    @Insert
    long insertUser(User user);

    @Update
    void updateUser(User user);

    @Query("UPDATE users SET points = points + :points WHERE id = :userId")
    void addPoints(long userId, int points);

    // ====== 新增：更新等级 ======
    @Query("UPDATE users SET level = :level WHERE id = :userId")
    void updateLevel(long userId, String level);

    // ====== 新增：更新签到时间 ======
    @Query("UPDATE users SET lastCheckInTime = :time WHERE id = :userId")
    void updateCheckInTime(long userId, long time);

    @Query("UPDATE users SET isLoggedIn = :isLoggedIn WHERE id = :userId")
    void updateLoginStatus(long userId, boolean isLoggedIn);

    @Query("SELECT * FROM users WHERE isLoggedIn = 1 LIMIT 1")
    User getCurrentLoggedInUser();

    @Query("UPDATE users SET isLoggedIn = 0")
    void logoutAll();
}