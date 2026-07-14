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
import com.example.foodorder.model.Dish;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class DishDao_Impl implements DishDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Dish> __insertionAdapterOfDish;

  private final EntityDeletionOrUpdateAdapter<Dish> __deletionAdapterOfDish;

  private final EntityDeletionOrUpdateAdapter<Dish> __updateAdapterOfDish;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllDishes;

  public DishDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDish = new EntityInsertionAdapter<Dish>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `dishes` (`id`,`name`,`description`,`price`,`imageUrl`,`category`,`isRecommended`,`isSpecial`,`rating`,`salesCount`,`localImageResId`,`quantity`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Dish value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDescription());
        }
        stmt.bindDouble(4, value.getPrice());
        if (value.getImageUrl() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImageUrl());
        }
        if (value.getCategory() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getCategory());
        }
        final int _tmp = value.isRecommended() ? 1 : 0;
        stmt.bindLong(7, _tmp);
        final int _tmp_1 = value.isSpecial() ? 1 : 0;
        stmt.bindLong(8, _tmp_1);
        stmt.bindDouble(9, value.getRating());
        stmt.bindLong(10, value.getSalesCount());
        stmt.bindLong(11, value.getLocalImageResId());
        stmt.bindLong(12, value.getQuantity());
      }
    };
    this.__deletionAdapterOfDish = new EntityDeletionOrUpdateAdapter<Dish>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `dishes` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Dish value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfDish = new EntityDeletionOrUpdateAdapter<Dish>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `dishes` SET `id` = ?,`name` = ?,`description` = ?,`price` = ?,`imageUrl` = ?,`category` = ?,`isRecommended` = ?,`isSpecial` = ?,`rating` = ?,`salesCount` = ?,`localImageResId` = ?,`quantity` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Dish value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDescription());
        }
        stmt.bindDouble(4, value.getPrice());
        if (value.getImageUrl() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getImageUrl());
        }
        if (value.getCategory() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getCategory());
        }
        final int _tmp = value.isRecommended() ? 1 : 0;
        stmt.bindLong(7, _tmp);
        final int _tmp_1 = value.isSpecial() ? 1 : 0;
        stmt.bindLong(8, _tmp_1);
        stmt.bindDouble(9, value.getRating());
        stmt.bindLong(10, value.getSalesCount());
        stmt.bindLong(11, value.getLocalImageResId());
        stmt.bindLong(12, value.getQuantity());
        stmt.bindLong(13, value.getId());
      }
    };
    this.__preparedStmtOfDeleteAllDishes = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM dishes";
        return _query;
      }
    };
  }

  @Override
  public void insertDish(final Dish dish) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfDish.insert(dish);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertDishes(final List<Dish> dishes) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfDish.insert(dishes);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteDish(final Dish dish) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfDish.handle(dish);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateDish(final Dish dish) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfDish.handle(dish);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAllDishes() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllDishes.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfDeleteAllDishes.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Dish>> getAllDishes() {
    final String _sql = "SELECT * FROM dishes ORDER BY category, id";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[]{"dishes"}, false, new Callable<List<Dish>>() {
      @Override
      public List<Dish> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
          final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
          final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final List<Dish> _result = new ArrayList<Dish>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Dish _item;
            _item = new Dish();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            _item.setPrice(_tmpPrice);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.setImageUrl(_tmpImageUrl);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final boolean _tmpIsRecommended;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
            _tmpIsRecommended = _tmp != 0;
            _item.setRecommended(_tmpIsRecommended);
            final boolean _tmpIsSpecial;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
            _tmpIsSpecial = _tmp_1 != 0;
            _item.setSpecial(_tmpIsSpecial);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            _item.setRating(_tmpRating);
            final int _tmpSalesCount;
            _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
            _item.setSalesCount(_tmpSalesCount);
            final int _tmpLocalImageResId;
            _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
            _item.setLocalImageResId(_tmpLocalImageResId);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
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
  public LiveData<List<Dish>> getDishesByCategory(final String category) {
    final String _sql = "SELECT * FROM dishes WHERE category = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    return __db.getInvalidationTracker().createLiveData(new String[]{"dishes"}, false, new Callable<List<Dish>>() {
      @Override
      public List<Dish> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
          final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
          final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final List<Dish> _result = new ArrayList<Dish>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Dish _item;
            _item = new Dish();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            _item.setPrice(_tmpPrice);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.setImageUrl(_tmpImageUrl);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final boolean _tmpIsRecommended;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
            _tmpIsRecommended = _tmp != 0;
            _item.setRecommended(_tmpIsRecommended);
            final boolean _tmpIsSpecial;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
            _tmpIsSpecial = _tmp_1 != 0;
            _item.setSpecial(_tmpIsSpecial);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            _item.setRating(_tmpRating);
            final int _tmpSalesCount;
            _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
            _item.setSalesCount(_tmpSalesCount);
            final int _tmpLocalImageResId;
            _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
            _item.setLocalImageResId(_tmpLocalImageResId);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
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
  public LiveData<List<Dish>> getRecommendedDishes() {
    final String _sql = "SELECT * FROM dishes WHERE isRecommended = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[]{"dishes"}, false, new Callable<List<Dish>>() {
      @Override
      public List<Dish> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
          final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
          final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final List<Dish> _result = new ArrayList<Dish>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Dish _item;
            _item = new Dish();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            _item.setPrice(_tmpPrice);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.setImageUrl(_tmpImageUrl);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final boolean _tmpIsRecommended;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
            _tmpIsRecommended = _tmp != 0;
            _item.setRecommended(_tmpIsRecommended);
            final boolean _tmpIsSpecial;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
            _tmpIsSpecial = _tmp_1 != 0;
            _item.setSpecial(_tmpIsSpecial);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            _item.setRating(_tmpRating);
            final int _tmpSalesCount;
            _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
            _item.setSalesCount(_tmpSalesCount);
            final int _tmpLocalImageResId;
            _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
            _item.setLocalImageResId(_tmpLocalImageResId);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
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
  public LiveData<List<Dish>> getSpecialDishes() {
    final String _sql = "SELECT * FROM dishes WHERE isSpecial = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[]{"dishes"}, false, new Callable<List<Dish>>() {
      @Override
      public List<Dish> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
          final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
          final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final List<Dish> _result = new ArrayList<Dish>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Dish _item;
            _item = new Dish();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            _item.setPrice(_tmpPrice);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.setImageUrl(_tmpImageUrl);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final boolean _tmpIsRecommended;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
            _tmpIsRecommended = _tmp != 0;
            _item.setRecommended(_tmpIsRecommended);
            final boolean _tmpIsSpecial;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
            _tmpIsSpecial = _tmp_1 != 0;
            _item.setSpecial(_tmpIsSpecial);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            _item.setRating(_tmpRating);
            final int _tmpSalesCount;
            _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
            _item.setSalesCount(_tmpSalesCount);
            final int _tmpLocalImageResId;
            _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
            _item.setLocalImageResId(_tmpLocalImageResId);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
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
  public Dish getDishById(final long dishId) {
    final String _sql = "SELECT * FROM dishes WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, dishId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
      final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
      final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
      final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
      final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
      final Dish _result;
      if(_cursor.moveToFirst()) {
        _result = new Dish();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _result.setName(_tmpName);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _result.setDescription(_tmpDescription);
        final double _tmpPrice;
        _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
        _result.setPrice(_tmpPrice);
        final String _tmpImageUrl;
        if (_cursor.isNull(_cursorIndexOfImageUrl)) {
          _tmpImageUrl = null;
        } else {
          _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
        }
        _result.setImageUrl(_tmpImageUrl);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _result.setCategory(_tmpCategory);
        final boolean _tmpIsRecommended;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
        _tmpIsRecommended = _tmp != 0;
        _result.setRecommended(_tmpIsRecommended);
        final boolean _tmpIsSpecial;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
        _tmpIsSpecial = _tmp_1 != 0;
        _result.setSpecial(_tmpIsSpecial);
        final double _tmpRating;
        _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
        _result.setRating(_tmpRating);
        final int _tmpSalesCount;
        _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
        _result.setSalesCount(_tmpSalesCount);
        final int _tmpLocalImageResId;
        _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
        _result.setLocalImageResId(_tmpLocalImageResId);
        final int _tmpQuantity;
        _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
        _result.setQuantity(_tmpQuantity);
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
  public Dish getDishByNameAndCategory(final String name, final String category) {
    final String _sql = "SELECT * FROM dishes WHERE name = ? AND category = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (name == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, name);
    }
    _argIndex = 2;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
      final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
      final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
      final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
      final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
      final Dish _result;
      if(_cursor.moveToFirst()) {
        _result = new Dish();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _result.setName(_tmpName);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _result.setDescription(_tmpDescription);
        final double _tmpPrice;
        _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
        _result.setPrice(_tmpPrice);
        final String _tmpImageUrl;
        if (_cursor.isNull(_cursorIndexOfImageUrl)) {
          _tmpImageUrl = null;
        } else {
          _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
        }
        _result.setImageUrl(_tmpImageUrl);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _result.setCategory(_tmpCategory);
        final boolean _tmpIsRecommended;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
        _tmpIsRecommended = _tmp != 0;
        _result.setRecommended(_tmpIsRecommended);
        final boolean _tmpIsSpecial;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
        _tmpIsSpecial = _tmp_1 != 0;
        _result.setSpecial(_tmpIsSpecial);
        final double _tmpRating;
        _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
        _result.setRating(_tmpRating);
        final int _tmpSalesCount;
        _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
        _result.setSalesCount(_tmpSalesCount);
        final int _tmpLocalImageResId;
        _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
        _result.setLocalImageResId(_tmpLocalImageResId);
        final int _tmpQuantity;
        _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
        _result.setQuantity(_tmpQuantity);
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
  public LiveData<List<Dish>> searchDishes(final String keyword) {
    final String _sql = "SELECT * FROM dishes WHERE name LIKE '%' || ? || '%' OR description LIKE '%' || ? || '%' ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (keyword == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, keyword);
    }
    _argIndex = 2;
    if (keyword == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, keyword);
    }
    return __db.getInvalidationTracker().createLiveData(new String[]{"dishes"}, false, new Callable<List<Dish>>() {
      @Override
      public List<Dish> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
          final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
          final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final List<Dish> _result = new ArrayList<Dish>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Dish _item;
            _item = new Dish();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            _item.setPrice(_tmpPrice);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.setImageUrl(_tmpImageUrl);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final boolean _tmpIsRecommended;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
            _tmpIsRecommended = _tmp != 0;
            _item.setRecommended(_tmpIsRecommended);
            final boolean _tmpIsSpecial;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
            _tmpIsSpecial = _tmp_1 != 0;
            _item.setSpecial(_tmpIsSpecial);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            _item.setRating(_tmpRating);
            final int _tmpSalesCount;
            _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
            _item.setSalesCount(_tmpSalesCount);
            final int _tmpLocalImageResId;
            _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
            _item.setLocalImageResId(_tmpLocalImageResId);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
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
  public List<Dish> searchDishesSync(final String keyword) {
    final String _sql = "SELECT * FROM dishes WHERE name LIKE '%' || ? || '%' OR description LIKE '%' || ? || '%' ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (keyword == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, keyword);
    }
    _argIndex = 2;
    if (keyword == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, keyword);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
      final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
      final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
      final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
      final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
      final List<Dish> _result = new ArrayList<Dish>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Dish _item;
        _item = new Dish();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item.setName(_tmpName);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item.setDescription(_tmpDescription);
        final double _tmpPrice;
        _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
        _item.setPrice(_tmpPrice);
        final String _tmpImageUrl;
        if (_cursor.isNull(_cursorIndexOfImageUrl)) {
          _tmpImageUrl = null;
        } else {
          _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
        }
        _item.setImageUrl(_tmpImageUrl);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item.setCategory(_tmpCategory);
        final boolean _tmpIsRecommended;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
        _tmpIsRecommended = _tmp != 0;
        _item.setRecommended(_tmpIsRecommended);
        final boolean _tmpIsSpecial;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
        _tmpIsSpecial = _tmp_1 != 0;
        _item.setSpecial(_tmpIsSpecial);
        final double _tmpRating;
        _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
        _item.setRating(_tmpRating);
        final int _tmpSalesCount;
        _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
        _item.setSalesCount(_tmpSalesCount);
        final int _tmpLocalImageResId;
        _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
        _item.setLocalImageResId(_tmpLocalImageResId);
        final int _tmpQuantity;
        _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
        _item.setQuantity(_tmpQuantity);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Dish> getAllDishesSync() {
    final String _sql = "SELECT * FROM dishes ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
      final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfIsRecommended = CursorUtil.getColumnIndexOrThrow(_cursor, "isRecommended");
      final int _cursorIndexOfIsSpecial = CursorUtil.getColumnIndexOrThrow(_cursor, "isSpecial");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfSalesCount = CursorUtil.getColumnIndexOrThrow(_cursor, "salesCount");
      final int _cursorIndexOfLocalImageResId = CursorUtil.getColumnIndexOrThrow(_cursor, "localImageResId");
      final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
      final List<Dish> _result = new ArrayList<Dish>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Dish _item;
        _item = new Dish();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item.setName(_tmpName);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item.setDescription(_tmpDescription);
        final double _tmpPrice;
        _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
        _item.setPrice(_tmpPrice);
        final String _tmpImageUrl;
        if (_cursor.isNull(_cursorIndexOfImageUrl)) {
          _tmpImageUrl = null;
        } else {
          _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
        }
        _item.setImageUrl(_tmpImageUrl);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item.setCategory(_tmpCategory);
        final boolean _tmpIsRecommended;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsRecommended);
        _tmpIsRecommended = _tmp != 0;
        _item.setRecommended(_tmpIsRecommended);
        final boolean _tmpIsSpecial;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsSpecial);
        _tmpIsSpecial = _tmp_1 != 0;
        _item.setSpecial(_tmpIsSpecial);
        final double _tmpRating;
        _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
        _item.setRating(_tmpRating);
        final int _tmpSalesCount;
        _tmpSalesCount = _cursor.getInt(_cursorIndexOfSalesCount);
        _item.setSalesCount(_tmpSalesCount);
        final int _tmpLocalImageResId;
        _tmpLocalImageResId = _cursor.getInt(_cursorIndexOfLocalImageResId);
        _item.setLocalImageResId(_tmpLocalImageResId);
        final int _tmpQuantity;
        _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
        _item.setQuantity(_tmpQuantity);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
