package com.arogyasahaya.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.arogyasahaya.data.entity.DoseStatus;
import com.arogyasahaya.data.entity.MedicineDoseLogEntity;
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
public final class MedicineDoseLogDao_Impl implements MedicineDoseLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MedicineDoseLogEntity> __insertionAdapterOfMedicineDoseLogEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteLogsForMedicine;

  public MedicineDoseLogDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMedicineDoseLogEntity = new EntityInsertionAdapter<MedicineDoseLogEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `medicine_dose_logs` (`id`,`medicineId`,`medicineName`,`slot`,`scheduledTime`,`loggedAt`,`status`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MedicineDoseLogEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getMedicineId());
        if (value.getMedicineName() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getMedicineName());
        }
        if (value.getSlot() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getSlot());
        }
        stmt.bindLong(5, value.getScheduledTime());
        stmt.bindLong(6, value.getLoggedAt());
        if (value.getStatus() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, __DoseStatus_enumToString(value.getStatus()));
        }
      }
    };
    this.__preparedStmtOfDeleteLogsForMedicine = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM medicine_dose_logs WHERE medicineId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertLog(final MedicineDoseLogEntity log,
      final Continuation<? super Long> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          long _result = __insertionAdapterOfMedicineDoseLogEntity.insertAndReturnId(log);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object deleteLogsForMedicine(final int medicineId,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteLogsForMedicine.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, medicineId);
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfDeleteLogsForMedicine.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Flow<List<MedicineDoseLogEntity>> getAllLogs() {
    final String _sql = "SELECT * FROM medicine_dose_logs ORDER BY scheduledTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"medicine_dose_logs"}, new Callable<List<MedicineDoseLogEntity>>() {
      @Override
      public List<MedicineDoseLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMedicineId = CursorUtil.getColumnIndexOrThrow(_cursor, "medicineId");
          final int _cursorIndexOfMedicineName = CursorUtil.getColumnIndexOrThrow(_cursor, "medicineName");
          final int _cursorIndexOfSlot = CursorUtil.getColumnIndexOrThrow(_cursor, "slot");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<MedicineDoseLogEntity> _result = new ArrayList<MedicineDoseLogEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final MedicineDoseLogEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpMedicineId;
            _tmpMedicineId = _cursor.getInt(_cursorIndexOfMedicineId);
            final String _tmpMedicineName;
            if (_cursor.isNull(_cursorIndexOfMedicineName)) {
              _tmpMedicineName = null;
            } else {
              _tmpMedicineName = _cursor.getString(_cursorIndexOfMedicineName);
            }
            final String _tmpSlot;
            if (_cursor.isNull(_cursorIndexOfSlot)) {
              _tmpSlot = null;
            } else {
              _tmpSlot = _cursor.getString(_cursorIndexOfSlot);
            }
            final long _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getLong(_cursorIndexOfScheduledTime);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            final DoseStatus _tmpStatus;
            _tmpStatus = __DoseStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            _item = new MedicineDoseLogEntity(_tmpId,_tmpMedicineId,_tmpMedicineName,_tmpSlot,_tmpScheduledTime,_tmpLoggedAt,_tmpStatus);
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
  public Flow<List<MedicineDoseLogEntity>> getLogsForDay(final long startOfDay,
      final long endOfDay) {
    final String _sql = "\n"
            + "        SELECT * FROM medicine_dose_logs \n"
            + "        WHERE scheduledTime >= ? AND scheduledTime <= ?\n"
            + "        ORDER BY scheduledTime ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startOfDay);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endOfDay);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"medicine_dose_logs"}, new Callable<List<MedicineDoseLogEntity>>() {
      @Override
      public List<MedicineDoseLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMedicineId = CursorUtil.getColumnIndexOrThrow(_cursor, "medicineId");
          final int _cursorIndexOfMedicineName = CursorUtil.getColumnIndexOrThrow(_cursor, "medicineName");
          final int _cursorIndexOfSlot = CursorUtil.getColumnIndexOrThrow(_cursor, "slot");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<MedicineDoseLogEntity> _result = new ArrayList<MedicineDoseLogEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final MedicineDoseLogEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpMedicineId;
            _tmpMedicineId = _cursor.getInt(_cursorIndexOfMedicineId);
            final String _tmpMedicineName;
            if (_cursor.isNull(_cursorIndexOfMedicineName)) {
              _tmpMedicineName = null;
            } else {
              _tmpMedicineName = _cursor.getString(_cursorIndexOfMedicineName);
            }
            final String _tmpSlot;
            if (_cursor.isNull(_cursorIndexOfSlot)) {
              _tmpSlot = null;
            } else {
              _tmpSlot = _cursor.getString(_cursorIndexOfSlot);
            }
            final long _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getLong(_cursorIndexOfScheduledTime);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            final DoseStatus _tmpStatus;
            _tmpStatus = __DoseStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            _item = new MedicineDoseLogEntity(_tmpId,_tmpMedicineId,_tmpMedicineName,_tmpSlot,_tmpScheduledTime,_tmpLoggedAt,_tmpStatus);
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
  public Flow<List<MedicineDoseLogEntity>> getRecentLogs(final long from) {
    final String _sql = "\n"
            + "        SELECT * FROM medicine_dose_logs \n"
            + "        WHERE scheduledTime >= ?\n"
            + "        ORDER BY scheduledTime DESC\n"
            + "        LIMIT 50\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, from);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"medicine_dose_logs"}, new Callable<List<MedicineDoseLogEntity>>() {
      @Override
      public List<MedicineDoseLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMedicineId = CursorUtil.getColumnIndexOrThrow(_cursor, "medicineId");
          final int _cursorIndexOfMedicineName = CursorUtil.getColumnIndexOrThrow(_cursor, "medicineName");
          final int _cursorIndexOfSlot = CursorUtil.getColumnIndexOrThrow(_cursor, "slot");
          final int _cursorIndexOfScheduledTime = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledTime");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<MedicineDoseLogEntity> _result = new ArrayList<MedicineDoseLogEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final MedicineDoseLogEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpMedicineId;
            _tmpMedicineId = _cursor.getInt(_cursorIndexOfMedicineId);
            final String _tmpMedicineName;
            if (_cursor.isNull(_cursorIndexOfMedicineName)) {
              _tmpMedicineName = null;
            } else {
              _tmpMedicineName = _cursor.getString(_cursorIndexOfMedicineName);
            }
            final String _tmpSlot;
            if (_cursor.isNull(_cursorIndexOfSlot)) {
              _tmpSlot = null;
            } else {
              _tmpSlot = _cursor.getString(_cursorIndexOfSlot);
            }
            final long _tmpScheduledTime;
            _tmpScheduledTime = _cursor.getLong(_cursorIndexOfScheduledTime);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            final DoseStatus _tmpStatus;
            _tmpStatus = __DoseStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            _item = new MedicineDoseLogEntity(_tmpId,_tmpMedicineId,_tmpMedicineName,_tmpSlot,_tmpScheduledTime,_tmpLoggedAt,_tmpStatus);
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
  public Object countTakenDoses(final long from, final Continuation<? super Integer> continuation) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) FROM medicine_dose_logs \n"
            + "        WHERE status = 'TAKEN' AND scheduledTime >= ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, from);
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

  @Override
  public Object countTotalDoses(final long from, final Continuation<? super Integer> continuation) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) FROM medicine_dose_logs \n"
            + "        WHERE scheduledTime >= ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, from);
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

  private String __DoseStatus_enumToString(final DoseStatus _value) {
    if (_value == null) {
      return null;
    } switch (_value) {
      case TAKEN: return "TAKEN";
      case SKIPPED: return "SKIPPED";
      case MISSED: return "MISSED";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private DoseStatus __DoseStatus_stringToEnum(final String _value) {
    if (_value == null) {
      return null;
    } switch (_value) {
      case "TAKEN": return DoseStatus.TAKEN;
      case "SKIPPED": return DoseStatus.SKIPPED;
      case "MISSED": return DoseStatus.MISSED;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
