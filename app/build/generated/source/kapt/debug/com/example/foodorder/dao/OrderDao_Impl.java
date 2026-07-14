package com.example.foodorder.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.foodorder.model.Order;
import com.example.foodorder.utils.Converters;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class OrderDao_Impl implements OrderDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Order> __insertionAdapterOfOrder;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Order> __updateAdapterOfOrder;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllOrders;

  public OrderDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfOrder = new EntityInsertionAdapter<Order>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `orders` (`id`,`orderNumber`,`userId`,`items`,`totalAmount`,`status`,`address`,`tableNumber`,`createTime`,`updateTime`,`estimatedDeliveryTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Order value) {
        stmt.bindLong(1, value.getId());
        if (value.getOrderNumber() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getOrderNumber());
        }
        stmt.bindLong(3, value.getUserId());
        if (value.getItems() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getItems());
        }
        stmt.bindDouble(5, value.getTotalAmount());
        if (value.getStatus() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getStatus());
        }
        if (value.getAddress() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getAddress());
        }
        if (value.getTableNumber() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getTableNumber());
        }
        final Long _tmp = __converters.dateToTimestamp(value.getCreateTime());
        if (_tmp == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindLong(9, _tmp);
        }
        final Long _tmp_1 = __converters.dateToTimestamp(value.getUpdateTime());
        if (_tmp_1 == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindLong(10, _tmp_1);
        }
        final Long _tmp_2 = __converters.dateToTimestamp(value.getEstimatedDeliveryTime());
        if (_tmp_2 == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindLong(11, _tmp_2);
        }
      }
    };
    this.__updateAdapterOfOrder = new EntityDeletionOrUpdateAdapter<Order>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `orders` SET `id` = ?,`orderNumber` = ?,`userId` = ?,`items` = ?,`totalAmount` = ?,`status` = ?,`address` = ?,`tableNumber` = ?,`createTime` = ?,`updateTime` = ?,`estimatedDeliveryTime` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Order value) {
        stmt.bindLong(1, value.getId());
        if (value.getOrderNumber() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getOrderNumber());
        }
        stmt.bindLong(3, value.getUserId());
        if (value.getItems() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getItems());
        }
        stmt.bindDouble(5, value.getTotalAmount());
        if (value.getStatus() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getStatus());
        }
        if (value.getAddress() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getAddress());
        }
        if (value.getTableNumber() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getTableNumber());
        }
        final Long _tmp = __converters.dateToTimestamp(value.getCreateTime());
        if (_tmp == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindLong(9, _tmp);
        }
        final Long _tmp_1 = __converters.dateToTimestamp(value.getUpdateTime());
        if (_tmp_1 == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindLong(10, _tmp_1);
        }
        final Long _tmp_2 = __converters.dateToTimestamp(value.getEstimatedDeliveryTime());
        if (_tmp_2 == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindLong(11, _tmp_2);
        }
        stmt.bindLong(12, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllOrders = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM orders";
        return _query;
      }
    };
  }

  @Override
  public long insertOrder(final Order order) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfOrder.insertAndReturnId(order);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateOrder(final Order order) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfOrder.handle(order);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllOrders() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllOrders.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllOrders.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Order>> getOrdersByUser(final long userId) {
    final String _sql = "SELECT * FROM orders WHERE userId = ? ORDER BY createTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[]{"orders"}, false, new Callable<List<Order>>() {
      @Override
      public List<Order> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfItems = CursorUtil.getColumnIndexOrThrow(_cursor, "items");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfTableNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "tableNumber");
          final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
          final int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
          final int _cursorIndexOfEstimatedDeliveryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedDeliveryTime");
          final List<Order> _result = new ArrayList<Order>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Order _item;
            _item = new Order();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpOrderNumber;
            if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
              _tmpOrderNumber = null;
            } else {
              _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
            }
            _item.setOrderNumber(_tmpOrderNumber);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            _item.setUserId(_tmpUserId);
            final String _tmpItems;
            if (_cursor.isNull(_cursorIndexOfItems)) {
              _tmpItems = null;
            } else {
              _tmpItems = _cursor.getString(_cursorIndexOfItems);
            }
            _item.setItems(_tmpItems);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            _item.setTotalAmount(_tmpTotalAmount);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            _item.setAddress(_tmpAddress);
            final String _tmpTableNumber;
            if (_cursor.isNull(_cursorIndexOfTableNumber)) {
              _tmpTableNumber = null;
            } else {
              _tmpTableNumber = _cursor.getString(_cursorIndexOfTableNumber);
            }
            _item.setTableNumber(_tmpTableNumber);
            final Date _tmpCreateTime;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreateTime)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
            }
            _tmpCreateTime = __converters.fromTimestamp(_tmp);
            _item.setCreateTime(_tmpCreateTime);
            final Date _tmpUpdateTime;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUpdateTime)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfUpdateTime);
            }
            _tmpUpdateTime = __converters.fromTimestamp(_tmp_1);
            _item.setUpdateTime(_tmpUpdateTime);
            final Date _tmpEstimatedDeliveryTime;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfEstimatedDeliveryTime)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfEstimatedDeliveryTime);
            }
            _tmpEstimatedDeliveryTime = __converters.fromTimestamp(_tmp_2);
            _item.setEstimatedDeliveryTime(_tmpEstimatedDeliveryTime);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<Order> getOrdersByUserSync(final long userId) {
    final String _sql = "SELECT * FROM orders WHERE userId = ? ORDER BY createTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfItems = CursorUtil.getColumnIndexOrThrow(_cursor, "items");
      final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final int _cursorIndexOfTableNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "tableNumber");
      final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
      final int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
      final int _cursorIndexOfEstimatedDeliveryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedDeliveryTime");
      final List<Order> _result = new ArrayList<Order>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Order _item;
        _item = new Order();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpOrderNumber;
        if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
          _tmpOrderNumber = null;
        } else {
          _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
        }
        _item.setOrderNumber(_tmpOrderNumber);
        final long _tmpUserId;
        _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
        _item.setUserId(_tmpUserId);
        final String _tmpItems;
        if (_cursor.isNull(_cursorIndexOfItems)) {
          _tmpItems = null;
        } else {
          _tmpItems = _cursor.getString(_cursorIndexOfItems);
        }
        _item.setItems(_tmpItems);
        final double _tmpTotalAmount;
        _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
        _item.setTotalAmount(_tmpTotalAmount);
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        _item.setStatus(_tmpStatus);
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _item.setAddress(_tmpAddress);
        final String _tmpTableNumber;
        if (_cursor.isNull(_cursorIndexOfTableNumber)) {
          _tmpTableNumber = null;
        } else {
          _tmpTableNumber = _cursor.getString(_cursorIndexOfTableNumber);
        }
        _item.setTableNumber(_tmpTableNumber);
        final Date _tmpCreateTime;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreateTime)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
        }
        _tmpCreateTime = __converters.fromTimestamp(_tmp);
        _item.setCreateTime(_tmpCreateTime);
        final Date _tmpUpdateTime;
        final Long _tmp_1;
        if (_cursor.isNull(_cursorIndexOfUpdateTime)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getLong(_cursorIndexOfUpdateTime);
        }
        _tmpUpdateTime = __converters.fromTimestamp(_tmp_1);
        _item.setUpdateTime(_tmpUpdateTime);
        final Date _tmpEstimatedDeliveryTime;
        final Long _tmp_2;
        if (_cursor.isNull(_cursorIndexOfEstimatedDeliveryTime)) {
          _tmp_2 = null;
        } else {
          _tmp_2 = _cursor.getLong(_cursorIndexOfEstimatedDeliveryTime);
        }
        _tmpEstimatedDeliveryTime = __converters.fromTimestamp(_tmp_2);
        _item.setEstimatedDeliveryTime(_tmpEstimatedDeliveryTime);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<Order>> getOrdersByStatus(final String status) {
    final String _sql = "SELECT * FROM orders WHERE status = ? ORDER BY createTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (status == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, status);
    }
    return __db.getInvalidationTracker().createLiveData(new String[]{"orders"}, false, new Callable<List<Order>>() {
      @Override
      public List<Order> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfItems = CursorUtil.getColumnIndexOrThrow(_cursor, "items");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfTableNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "tableNumber");
          final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
          final int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
          final int _cursorIndexOfEstimatedDeliveryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedDeliveryTime");
          final List<Order> _result = new ArrayList<Order>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Order _item;
            _item = new Order();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpOrderNumber;
            if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
              _tmpOrderNumber = null;
            } else {
              _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
            }
            _item.setOrderNumber(_tmpOrderNumber);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            _item.setUserId(_tmpUserId);
            final String _tmpItems;
            if (_cursor.isNull(_cursorIndexOfItems)) {
              _tmpItems = null;
            } else {
              _tmpItems = _cursor.getString(_cursorIndexOfItems);
            }
            _item.setItems(_tmpItems);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            _item.setTotalAmount(_tmpTotalAmount);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item.setStatus(_tmpStatus);
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            _item.setAddress(_tmpAddress);
            final String _tmpTableNumber;
            if (_cursor.isNull(_cursorIndexOfTableNumber)) {
              _tmpTableNumber = null;
            } else {
              _tmpTableNumber = _cursor.getString(_cursorIndexOfTableNumber);
            }
            _item.setTableNumber(_tmpTableNumber);
            final Date _tmpCreateTime;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreateTime)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
            }
            _tmpCreateTime = __converters.fromTimestamp(_tmp);
            _item.setCreateTime(_tmpCreateTime);
            final Date _tmpUpdateTime;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUpdateTime)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfUpdateTime);
            }
            _tmpUpdateTime = __converters.fromTimestamp(_tmp_1);
            _item.setUpdateTime(_tmpUpdateTime);
            final Date _tmpEstimatedDeliveryTime;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfEstimatedDeliveryTime)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfEstimatedDeliveryTime);
            }
            _tmpEstimatedDeliveryTime = __converters.fromTimestamp(_tmp_2);
            _item.setEstimatedDeliveryTime(_tmpEstimatedDeliveryTime);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Order getOrderById(final long orderId) {
    final String _sql = "SELECT * FROM orders WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, orderId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfItems = CursorUtil.getColumnIndexOrThrow(_cursor, "items");
      final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final int _cursorIndexOfTableNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "tableNumber");
      final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
      final int _cursorIndexOfUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "updateTime");
      final int _cursorIndexOfEstimatedDeliveryTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedDeliveryTime");
      final Order _result;
      if(_cursor.moveToFirst()) {
        _result = new Order();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpOrderNumber;
        if (_cursor.isNull(_cursorIndexOfOrderNumber)) {
          _tmpOrderNumber = null;
        } else {
          _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
        }
        _result.setOrderNumber(_tmpOrderNumber);
        final long _tmpUserId;
        _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
        _result.setUserId(_tmpUserId);
        final String _tmpItems;
        if (_cursor.isNull(_cursorIndexOfItems)) {
          _tmpItems = null;
        } else {
          _tmpItems = _cursor.getString(_cursorIndexOfItems);
        }
        _result.setItems(_tmpItems);
        final double _tmpTotalAmount;
        _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
        _result.setTotalAmount(_tmpTotalAmount);
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        _result.setStatus(_tmpStatus);
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _result.setAddress(_tmpAddress);
        final String _tmpTableNumber;
        if (_cursor.isNull(_cursorIndexOfTableNumber)) {
          _tmpTableNumber = null;
        } else {
          _tmpTableNumber = _cursor.getString(_cursorIndexOfTableNumber);
        }
        _result.setTableNumber(_tmpTableNumber);
        final Date _tmpCreateTime;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreateTime)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
        }
        _tmpCreateTime = __converters.fromTimestamp(_tmp);
        _result.setCreateTime(_tmpCreateTime);
        final Date _tmpUpdateTime;
        final Long _tmp_1;
        if (_cursor.isNull(_cursorIndexOfUpdateTime)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getLong(_cursorIndexOfUpdateTime);
        }
        _tmpUpdateTime = __converters.fromTimestamp(_tmp_1);
        _result.setUpdateTime(_tmpUpdateTime);
        final Date _tmpEstimatedDeliveryTime;
        final Long _tmp_2;
        if (_cursor.isNull(_cursorIndexOfEstimatedDeliveryTime)) {
          _tmp_2 = null;
        } else {
          _tmp_2 = _cursor.getLong(_cursorIndexOfEstimatedDeliveryTime);
        }
        _tmpEstimatedDeliveryTime = __converters.fromTimestamp(_tmp_2);
        _result.setEstimatedDeliveryTime(_tmpEstimatedDeliveryTime);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<Integer> getPendingOrderCount() {
    final String _sql = "SELECT COUNT(*) FROM orders WHERE status = '待接单'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[]{"orders"}, false, new Callable<Integer>() {
      @Override
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if(_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
