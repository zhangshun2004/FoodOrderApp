package com.example.foodorder.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.foodorder.model.Order;
import java.util.List;

@Dao
public interface OrderDao {

    // 异步查询（用于 LiveData）
    @Query("SELECT * FROM orders WHERE userId = :userId ORDER BY createTime DESC")
    LiveData<List<Order>> getOrdersByUser(long userId);

    // 同步查询（用于直接获取）
    @Query("SELECT * FROM orders WHERE userId = :userId ORDER BY createTime DESC")
    List<Order> getOrdersByUserSync(long userId);

    @Query("SELECT * FROM orders WHERE status = :status ORDER BY createTime DESC")
    LiveData<List<Order>> getOrdersByStatus(String status);

    @Insert
    long insertOrder(Order order);

    @Update
    void updateOrder(Order order);

    @Query("SELECT * FROM orders WHERE id = :orderId")
    Order getOrderById(long orderId);

    @Query("SELECT COUNT(*) FROM orders WHERE status = '待接单'")
    LiveData<Integer> getPendingOrderCount();

    @Query("DELETE FROM orders")
    void deleteAllOrders();
}