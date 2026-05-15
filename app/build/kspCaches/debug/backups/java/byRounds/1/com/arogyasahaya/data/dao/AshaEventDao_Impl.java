package com.arogyasahaya.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.arogyasahaya.data.entity.AshaEventEntity;
import com.arogyasahaya.data.entity.AshaEventType;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalArgumentException;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AshaEventDao_Impl implements AshaEventDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<AshaEventEntity> __insertionAdapterOfAshaEventEntity;

  private final EntityInsertionAdapter<AshaEventEntity> __insertionAdapterOfAshaEventEntity_1;

  private final EntityDeletionOrUpdateAdapter<AshaEventEntity> __deletionAdapterOfAshaEventEntity;

  public AshaEventDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAshaEventEntity = new EntityInsertionAdapter<AshaEventEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `asha_events` (`id`,`title`,`description`,`eventDate`,`location`,`eventType`,`isSimulated`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AshaEventEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getTitle() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getTitle());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDescription());
        }
        stmt.bindLong(4, value.getEventDate());
        if (value.getLocation() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getLocation());
        }
        if (value.getEventType() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, __AshaEventType_enumToString(value.getEventType()));
        }
        final int _tmp = value.isSimulated() ? 1 : 0;
        stmt.bindLong(7, _tmp);
      }
    };
    this.__insertionAdapterOfAshaEventEntity_1 = new EntityInsertionAdapter<AshaEventEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR IGNORE INTO `asha_events` (`id`,`title`,`description`,`eventDate`,`location`,`eventType`,`isSimulated`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AshaEventEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getTitle() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getTitle());
        }
        if (value.getDescription() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDescription());
        }
        stmt.bindLong(4, value.getEventDate());
        if (value.getLocation() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getLocation());
        }
        if (value.getEventType() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, __AshaEventType_enumToString(value.getEventType()));
        }
        final int _tmp = value.isSimulated() ? 1 : 0;
        stmt.bindLong(7, _tmp);
      }
    };
    this.__deletionAdapterOfAshaEventEntity = new EntityDeletionOrUpdateAdapter<AshaEventEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `asha_events` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AshaEventEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
  }

  @Override
  public Object insertEvent(final AshaEventEntity event,
      final Continuation<? super Long> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          long _result = __insertionAdapterOfAshaEventEntity.insertAndReturnId(event);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object insertEvents(final List<AshaEventEntity> events,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfAshaEventEntity_1.insert(events);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object deleteEvent(final AshaEventEntity event,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfAshaEventEntity.handle(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Flow<List<AshaEventEntity>> getAllEvents() {
    final String _sql = "SELECT * FROM asha_events ORDER BY eventDate ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"asha_events"}, new Callable<List<AshaEventEntity>>() {
      @Override
      public List<AshaEventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEventDate = CursorUtil.getColumnIndexOrThrow(_cursor, "eventDate");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfEventType = CursorUtil.getColumnIndexOrThrow(_cursor, "eventType");
          final int _cursorIndexOfIsSimulated = CursorUtil.getColumnIndexOrThrow(_cursor, "isSimulated");
          final List<AshaEventEntity> _result = new ArrayList<AshaEventEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final AshaEventEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final long _tmpEventDate;
            _tmpEventDate = _cursor.getLong(_cursorIndexOfEventDate);
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final AshaEventType _tmpEventType;
            _tmpEventType = __AshaEventType_stringToEnum(_cursor.getString(_cursorIndexOfEventType));
            final boolean _tmpIsSimulated;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSimulated);
            _tmpIsSimulated = _tmp != 0;
            _item = new AshaEventEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEventDate,_tmpLocation,_tmpEventType,_tmpIsSimulated);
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
  public Flow<List<AshaEventEntity>> getUpcomingEvents(final long from) {
    final String _sql = "SELECT * FROM asha_events WHERE eventDate >= ? ORDER BY eventDate ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, from);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"asha_events"}, new Callable<List<AshaEventEntity>>() {
      @Override
      public List<AshaEventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEventDate = CursorUtil.getColumnIndexOrThrow(_cursor, "eventDate");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfEventType = CursorUtil.getColumnIndexOrThrow(_cursor, "eventType");
          final int _cursorIndexOfIsSimulated = CursorUtil.getColumnIndexOrThrow(_cursor, "isSimulated");
          final List<AshaEventEntity> _result = new ArrayList<AshaEventEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final AshaEventEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final long _tmpEventDate;
            _tmpEventDate = _cursor.getLong(_cursorIndexOfEventDate);
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final AshaEventType _tmpEventType;
            _tmpEventType = __AshaEventType_stringToEnum(_cursor.getString(_cursorIndexOfEventType));
            final boolean _tmpIsSimulated;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSimulated);
            _tmpIsSimulated = _tmp != 0;
            _item = new AshaEventEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEventDate,_tmpLocation,_tmpEventType,_tmpIsSimulated);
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
  public Flow<List<AshaEventEntity>> getEventsForMonth(final long startOfMonth,
      final long endOfMonth) {
    final String _sql = "SELECT * FROM asha_events WHERE eventDate >= ? AND eventDate <= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startOfMonth);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endOfMonth);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"asha_events"}, new Callable<List<AshaEventEntity>>() {
      @Override
      public List<AshaEventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfEventDate = CursorUtil.getColumnIndexOrThrow(_cursor, "eventDate");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfEventType = CursorUtil.getColumnIndexOrThrow(_cursor, "eventType");
          final int _cursorIndexOfIsSimulated = CursorUtil.getColumnIndexOrThrow(_cursor, "isSimulated");
          final List<AshaEventEntity> _result = new ArrayList<AshaEventEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final AshaEventEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final long _tmpEventDate;
            _tmpEventDate = _cursor.getLong(_cursorIndexOfEventDate);
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final AshaEventType _tmpEventType;
            _tmpEventType = __AshaEventType_stringToEnum(_cursor.getString(_cursorIndexOfEventType));
            final boolean _tmpIsSimulated;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSimulated);
            _tmpIsSimulated = _tmp != 0;
            _item = new AshaEventEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpEventDate,_tmpLocation,_tmpEventType,_tmpIsSimulated);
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
  public Object getEventCount(final Continuation<? super Integer> continuation) {
    final String _sql = "SELECT COUNT(*) FROM asha_events";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if(_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, continuation);
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private String __AshaEventType_enumToString(final AshaEventType _value) {
    if (_value == null) {
      return null;
    } switch (_value) {
      case HEALTH_CAMP: return "HEALTH_CAMP";
      case ASHA_VISIT: return "ASHA_VISIT";
      case VACCINATION: return "VACCINATION";
      case WELLNESS_CHECK: return "WELLNESS_CHECK";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private AshaEventType __AshaEventType_stringToEnum(final String _value) {
    if (_value == null) {
      return null;
    } switch (_value) {
      case "HEALTH_CAMP": return AshaEventType.HEALTH_CAMP;
      case "ASHA_VISIT": return AshaEventType.ASHA_VISIT;
      case "VACCINATION": return AshaEventType.VACCINATION;
      case "WELLNESS_CHECK": return AshaEventType.WELLNESS_CHECK;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
