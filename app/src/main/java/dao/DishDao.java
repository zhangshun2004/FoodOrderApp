package com.example.foodorder.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.foodorder.model.Dish;
import java.util.List;

@Dao
public interface DishDao {

    @Query("SELECT * FROM dishes ORDER BY category, id")
    LiveData<List<Dish>> getAllDishes();

    @Query("SELECT * FROM dishes WHERE category = :category")
    LiveData<List<Dish>> getDishesByCategory(String category);

    @Query("SELECT * FROM dishes WHERE isRecommended = 1")
    LiveData<List<Dish>> getRecommendedDishes();

    @Query("SELECT * FROM dishes WHERE isSpecial = 1")
    LiveData<List<Dish>> getSpecialDishes();

    @Query("SELECT * FROM dishes WHERE id = :dishId")
    Dish getDishById(long dishId);

    @Query("SELECT * FROM dishes WHERE name = :name AND category = :category LIMIT 1")
    Dish getDishByNameAndCategory(String name, String category);

    // 传统中文搜索
    @Query("SELECT * FROM dishes WHERE name LIKE '%' || :keyword || '%' OR description LIKE '%' || :keyword || '%' ORDER BY name")
    LiveData<List<Dish>> searchDishes(String keyword);

    // 同步搜索
    @Query("SELECT * FROM dishes WHERE name LIKE '%' || :keyword || '%' OR description LIKE '%' || :keyword || '%' ORDER BY name")
    List<Dish> searchDishesSync(String keyword);

    // 获取所有菜品（用于拼音搜索）
    @Query("SELECT * FROM dishes ORDER BY name")
    List<Dish> getAllDishesSync();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertDish(Dish dish);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertDishes(List<Dish> dishes);

    @Update
    void updateDish(Dish dish);

    @Delete
    void deleteDish(Dish dish);

    @Query("DELETE FROM dishes")
    void deleteAllDishes();
}