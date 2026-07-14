package com.example.foodorder.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.example.foodorder.dao.DishDao;
import com.example.foodorder.dao.OrderDao;
import com.example.foodorder.dao.UserDao;
import com.example.foodorder.model.Dish;
import com.example.foodorder.model.Order;
import com.example.foodorder.model.User;
import com.example.foodorder.utils.Converters;

@Database(
        entities = {Dish.class, Order.class, User.class},
        version = 5,  // ← 确保是 5
        exportSchema = false
)
@TypeConverters(Converters.class)
public abstract class AppDatabase extends RoomDatabase {

    public abstract DishDao dishDao();
    public abstract OrderDao orderDao();
    public abstract UserDao userDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "food_order_database"
                            )
                            .fallbackToDestructiveMigration()  // ← 确保这一行存在
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}