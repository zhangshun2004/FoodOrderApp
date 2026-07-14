package com.example.foodorder.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.foodorder.model.User;
import com.example.foodorder.utils.Converters;
import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@SuppressWarnings({"unchecked", "deprecation"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<User> __insertionAdapterOfUser;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<User> __updateAdapterOfUser;

  private final SharedSQLiteStatement __preparedStmtOfUpdatePassword;

  private final SharedSQLiteStatement __preparedStmtOfAddPoints;

  private final SharedSQLiteStatement __preparedStmtOfUpdateLevel;

  private final SharedSQLiteStatement __preparedStmtOfUpdateCheckInTime;

  private final SharedSQLiteStatement __preparedStmtOfUpdateLoginStatus;

  private final SharedSQLiteStatement __preparedStmtOfLogoutAll;

  public UserDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUser = new EntityInsertionAdapter<User>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `users` (`id`,`name`,`phone`,`password`,`avatar`,`points`,`level`,`address`,`createTime`,`isLoggedIn`,`lastCheckInTime`,`levelHistory`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, User value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        if (value.getPhone() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getPhone());
        }
        if (value.getPassword() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getPassword());
        }
        if (value.getAvatar() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getAvatar());
        }
        stmt.bindLong(6, value.getPoints());
        if (value.getLevel() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getLevel());
        }
        if (value.getAddress() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getAddress());
        }
        final Long _tmp = __converters.dateToTimestamp(value.getCreateTime());
        if (_tmp == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindLong(9, _tmp);
        }
        final int _tmp_1 = value.isLoggedIn() ? 1 : 0;
        stmt.bindLong(10, _tmp_1);
        stmt.bindLong(11, value.getLastCheckInTime());
        if (value.getLevelHistory() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getLevelHistory());
        }
      }
    };
    this.__updateAdapterOfUser = new EntityDeletionOrUpdateAdapter<User>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `users` SET `id` = ?,`name` = ?,`phone` = ?,`password` = ?,`avatar` = ?,`points` = ?,`level` = ?,`address` = ?,`createTime` = ?,`isLoggedIn` = ?,`lastCheckInTime` = ?,`levelHistory` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, User value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        if (value.getPhone() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getPhone());
        }
        if (value.getPassword() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getPassword());
        }
        if (value.getAvatar() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getAvatar());
        }
        stmt.bindLong(6, value.getPoints());
        if (value.getLevel() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getLevel());
        }
        if (value.getAddress() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getAddress());
        }
        final Long _tmp = __converters.dateToTimestamp(value.getCreateTime());
        if (_tmp == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindLong(9, _tmp);
        }
        final int _tmp_1 = value.isLoggedIn() ? 1 : 0;
        stmt.bindLong(10, _tmp_1);
        stmt.bindLong(11, value.getLastCheckInTime());
        if (value.getLevelHistory() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getLevelHistory());
        }
        stmt.bindLong(13, value.getId());
      }
    };
    this.__preparedStmtOfUpdatePassword = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE users SET password = ? WHERE phone = ?";
        return _query;
      }
    };
    this.__preparedStmtOfAddPoints = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE users SET points = points + ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateLevel = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE users SET level = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateCheckInTime = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE users SET lastCheckInTime = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateLoginStatus = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE users SET isLoggedIn = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfLogoutAll = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE users SET isLoggedIn = 0";
        return _query;
      }
    };
  }

  @Override
  public long insertUser(final User user) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfUser.insertAndReturnId(user);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateUser(final User user) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfUser.handle(user);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updatePassword(final String phone, final String newPassword) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdatePassword.acquire();
    int _argIndex = 1;
    if (newPassword == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, newPassword);
    }
    _argIndex = 2;
    if (phone == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, phone);
    }
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdatePassword.release(_stmt);
    }
  }

  @Override
  public void addPoints(final long userId, final int points) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfAddPoints.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, points);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, userId);
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfAddPoints.release(_stmt);
    }
  }

  @Override
  public void updateLevel(final long userId, final String level) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateLevel.acquire();
    int _argIndex = 1;
    if (level == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, level);
    }
    _argIndex = 2;
    _stmt.bindLong(_argIndex, userId);
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateLevel.release(_stmt);
    }
  }

  @Override
  public void updateCheckInTime(final long userId, final long time) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateCheckInTime.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, time);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, userId);
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateCheckInTime.release(_stmt);
    }
  }

  @Override
  public void updateLoginStatus(final long userId, final boolean isLoggedIn) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateLoginStatus.acquire();
    int _argIndex = 1;
    final int _tmp = isLoggedIn ? 1 : 0;
    _stmt.bindLong(_argIndex, _tmp);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, userId);
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateLoginStatus.release(_stmt);
    }
  }

  @Override
  public void logoutAll() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfLogoutAll.acquire();
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfLogoutAll.release(_stmt);
    }
  }

  @Override
  public User getUserById(final long userId) {
    final String _sql = "SELECT * FROM users WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
      final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
      final int _cursorIndexOfAvatar = CursorUtil.getColumnIndexOrThrow(_cursor, "avatar");
      final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
      final int _cursorIndexOfLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "level");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
      final int _cursorIndexOfIsLoggedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isLoggedIn");
      final int _cursorIndexOfLastCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCheckInTime");
      final int _cursorIndexOfLevelHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "levelHistory");
      final User _result;
      if(_cursor.moveToFirst()) {
        _result = new User();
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
        final String _tmpPhone;
        if (_cursor.isNull(_cursorIndexOfPhone)) {
          _tmpPhone = null;
        } else {
          _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
        }
        _result.setPhone(_tmpPhone);
        final String _tmpPassword;
        if (_cursor.isNull(_cursorIndexOfPassword)) {
          _tmpPassword = null;
        } else {
          _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
        }
        _result.setPassword(_tmpPassword);
        final String _tmpAvatar;
        if (_cursor.isNull(_cursorIndexOfAvatar)) {
          _tmpAvatar = null;
        } else {
          _tmpAvatar = _cursor.getString(_cursorIndexOfAvatar);
        }
        _result.setAvatar(_tmpAvatar);
        final int _tmpPoints;
        _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
        _result.setPoints(_tmpPoints);
        final String _tmpLevel;
        if (_cursor.isNull(_cursorIndexOfLevel)) {
          _tmpLevel = null;
        } else {
          _tmpLevel = _cursor.getString(_cursorIndexOfLevel);
        }
        _result.setLevel(_tmpLevel);
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _result.setAddress(_tmpAddress);
        final Date _tmpCreateTime;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreateTime)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
        }
        _tmpCreateTime = __converters.fromTimestamp(_tmp);
        _result.setCreateTime(_tmpCreateTime);
        final boolean _tmpIsLoggedIn;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsLoggedIn);
        _tmpIsLoggedIn = _tmp_1 != 0;
        _result.setLoggedIn(_tmpIsLoggedIn);
        final long _tmpLastCheckInTime;
        _tmpLastCheckInTime = _cursor.getLong(_cursorIndexOfLastCheckInTime);
        _result.setLastCheckInTime(_tmpLastCheckInTime);
        final String _tmpLevelHistory;
        if (_cursor.isNull(_cursorIndexOfLevelHistory)) {
          _tmpLevelHistory = null;
        } else {
          _tmpLevelHistory = _cursor.getString(_cursorIndexOfLevelHistory);
        }
        _result.setLevelHistory(_tmpLevelHistory);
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
  public User getUserByPhone(final String phone) {
    final String _sql = "SELECT * FROM users WHERE phone = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (phone == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, phone);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
      final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
      final int _cursorIndexOfAvatar = CursorUtil.getColumnIndexOrThrow(_cursor, "avatar");
      final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
      final int _cursorIndexOfLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "level");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
      final int _cursorIndexOfIsLoggedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isLoggedIn");
      final int _cursorIndexOfLastCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCheckInTime");
      final int _cursorIndexOfLevelHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "levelHistory");
      final User _result;
      if(_cursor.moveToFirst()) {
        _result = new User();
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
        final String _tmpPhone;
        if (_cursor.isNull(_cursorIndexOfPhone)) {
          _tmpPhone = null;
        } else {
          _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
        }
        _result.setPhone(_tmpPhone);
        final String _tmpPassword;
        if (_cursor.isNull(_cursorIndexOfPassword)) {
          _tmpPassword = null;
        } else {
          _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
        }
        _result.setPassword(_tmpPassword);
        final String _tmpAvatar;
        if (_cursor.isNull(_cursorIndexOfAvatar)) {
          _tmpAvatar = null;
        } else {
          _tmpAvatar = _cursor.getString(_cursorIndexOfAvatar);
        }
        _result.setAvatar(_tmpAvatar);
        final int _tmpPoints;
        _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
        _result.setPoints(_tmpPoints);
        final String _tmpLevel;
        if (_cursor.isNull(_cursorIndexOfLevel)) {
          _tmpLevel = null;
        } else {
          _tmpLevel = _cursor.getString(_cursorIndexOfLevel);
        }
        _result.setLevel(_tmpLevel);
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _result.setAddress(_tmpAddress);
        final Date _tmpCreateTime;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreateTime)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
        }
        _tmpCreateTime = __converters.fromTimestamp(_tmp);
        _result.setCreateTime(_tmpCreateTime);
        final boolean _tmpIsLoggedIn;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsLoggedIn);
        _tmpIsLoggedIn = _tmp_1 != 0;
        _result.setLoggedIn(_tmpIsLoggedIn);
        final long _tmpLastCheckInTime;
        _tmpLastCheckInTime = _cursor.getLong(_cursorIndexOfLastCheckInTime);
        _result.setLastCheckInTime(_tmpLastCheckInTime);
        final String _tmpLevelHistory;
        if (_cursor.isNull(_cursorIndexOfLevelHistory)) {
          _tmpLevelHistory = null;
        } else {
          _tmpLevelHistory = _cursor.getString(_cursorIndexOfLevelHistory);
        }
        _result.setLevelHistory(_tmpLevelHistory);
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
  public User login(final String phone, final String password) {
    final String _sql = "SELECT * FROM users WHERE phone = ? AND password = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (phone == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, phone);
    }
    _argIndex = 2;
    if (password == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, password);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
      final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
      final int _cursorIndexOfAvatar = CursorUtil.getColumnIndexOrThrow(_cursor, "avatar");
      final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
      final int _cursorIndexOfLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "level");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
      final int _cursorIndexOfIsLoggedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isLoggedIn");
      final int _cursorIndexOfLastCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCheckInTime");
      final int _cursorIndexOfLevelHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "levelHistory");
      final User _result;
      if(_cursor.moveToFirst()) {
        _result = new User();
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
        final String _tmpPhone;
        if (_cursor.isNull(_cursorIndexOfPhone)) {
          _tmpPhone = null;
        } else {
          _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
        }
        _result.setPhone(_tmpPhone);
        final String _tmpPassword;
        if (_cursor.isNull(_cursorIndexOfPassword)) {
          _tmpPassword = null;
        } else {
          _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
        }
        _result.setPassword(_tmpPassword);
        final String _tmpAvatar;
        if (_cursor.isNull(_cursorIndexOfAvatar)) {
          _tmpAvatar = null;
        } else {
          _tmpAvatar = _cursor.getString(_cursorIndexOfAvatar);
        }
        _result.setAvatar(_tmpAvatar);
        final int _tmpPoints;
        _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
        _result.setPoints(_tmpPoints);
        final String _tmpLevel;
        if (_cursor.isNull(_cursorIndexOfLevel)) {
          _tmpLevel = null;
        } else {
          _tmpLevel = _cursor.getString(_cursorIndexOfLevel);
        }
        _result.setLevel(_tmpLevel);
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _result.setAddress(_tmpAddress);
        final Date _tmpCreateTime;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreateTime)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
        }
        _tmpCreateTime = __converters.fromTimestamp(_tmp);
        _result.setCreateTime(_tmpCreateTime);
        final boolean _tmpIsLoggedIn;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsLoggedIn);
        _tmpIsLoggedIn = _tmp_1 != 0;
        _result.setLoggedIn(_tmpIsLoggedIn);
        final long _tmpLastCheckInTime;
        _tmpLastCheckInTime = _cursor.getLong(_cursorIndexOfLastCheckInTime);
        _result.setLastCheckInTime(_tmpLastCheckInTime);
        final String _tmpLevelHistory;
        if (_cursor.isNull(_cursorIndexOfLevelHistory)) {
          _tmpLevelHistory = null;
        } else {
          _tmpLevelHistory = _cursor.getString(_cursorIndexOfLevelHistory);
        }
        _result.setLevelHistory(_tmpLevelHistory);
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
  public int checkPhoneExists(final String phone) {
    final String _sql = "SELECT COUNT(*) FROM users WHERE phone = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (phone == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, phone);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if(_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public User getCurrentLoggedInUser() {
    final String _sql = "SELECT * FROM users WHERE isLoggedIn = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
      final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
      final int _cursorIndexOfAvatar = CursorUtil.getColumnIndexOrThrow(_cursor, "avatar");
      final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
      final int _cursorIndexOfLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "level");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final int _cursorIndexOfCreateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "createTime");
      final int _cursorIndexOfIsLoggedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isLoggedIn");
      final int _cursorIndexOfLastCheckInTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCheckInTime");
      final int _cursorIndexOfLevelHistory = CursorUtil.getColumnIndexOrThrow(_cursor, "levelHistory");
      final User _result;
      if(_cursor.moveToFirst()) {
        _result = new User();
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
        final String _tmpPhone;
        if (_cursor.isNull(_cursorIndexOfPhone)) {
          _tmpPhone = null;
        } else {
          _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
        }
        _result.setPhone(_tmpPhone);
        final String _tmpPassword;
        if (_cursor.isNull(_cursorIndexOfPassword)) {
          _tmpPassword = null;
        } else {
          _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
        }
        _result.setPassword(_tmpPassword);
        final String _tmpAvatar;
        if (_cursor.isNull(_cursorIndexOfAvatar)) {
          _tmpAvatar = null;
        } else {
          _tmpAvatar = _cursor.getString(_cursorIndexOfAvatar);
        }
        _result.setAvatar(_tmpAvatar);
        final int _tmpPoints;
        _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
        _result.setPoints(_tmpPoints);
        final String _tmpLevel;
        if (_cursor.isNull(_cursorIndexOfLevel)) {
          _tmpLevel = null;
        } else {
          _tmpLevel = _cursor.getString(_cursorIndexOfLevel);
        }
        _result.setLevel(_tmpLevel);
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _result.setAddress(_tmpAddress);
        final Date _tmpCreateTime;
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreateTime)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreateTime);
        }
        _tmpCreateTime = __converters.fromTimestamp(_tmp);
        _result.setCreateTime(_tmpCreateTime);
        final boolean _tmpIsLoggedIn;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsLoggedIn);
        _tmpIsLoggedIn = _tmp_1 != 0;
        _result.setLoggedIn(_tmpIsLoggedIn);
        final long _tmpLastCheckInTime;
        _tmpLastCheckInTime = _cursor.getLong(_cursorIndexOfLastCheckInTime);
        _result.setLastCheckInTime(_tmpLastCheckInTime);
        final String _tmpLevelHistory;
        if (_cursor.isNull(_cursorIndexOfLevelHistory)) {
          _tmpLevelHistory = null;
        } else {
          _tmpLevelHistory = _cursor.getString(_cursorIndexOfLevelHistory);
        }
        _result.setLevelHistory(_tmpLevelHistory);
      } else {
        _result = null;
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
