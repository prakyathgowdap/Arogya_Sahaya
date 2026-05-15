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
import com.arogyasahaya.data.entity.VitalLogEntity;
import java.lang.Class;
import java.lang.Exception;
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
public final class VitalLogDao_Impl implements VitalLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VitalLogEntity> __insertionAdapterOfVitalLogEntity;

  private final EntityDeletionOrUpdateAdapter<VitalLogEntity> __deletionAdapterOfVitalLogEntity;

  private final EntityDeletionOrUpdateAdapter<VitalLogEntity> __updateAdapterOfVitalLogEntity;

  public VitalLogDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVitalLogEntity = new EntityInsertionAdapter<VitalLogEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `vital_logs` (`id`,`bpSystolic`,`bpDiastolic`,`heartRate`,`bloodGlucose`,`loggedAt`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, VitalLogEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getBpSystolic());
        stmt.bindLong(3, value.getBpDiastolic());
        stmt.bindLong(4, value.getHeartRate());
        stmt.bindDouble(5, value.getBloodGlucose());
        stmt.bindLong(6, value.getLoggedAt());
        if (value.getNotes() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getNotes());
        }
      }
    };
    this.__deletionAdapterOfVitalLogEntity = new EntityDeletionOrUpdateAdapter<VitalLogEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `vital_logs` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, VitalLogEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfVitalLogEntity = new EntityDeletionOrUpdateAdapter<VitalLogEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `vital_logs` SET `id` = ?,`bpSystolic` = ?,`bpDiastolic` = ?,`heartRate` = ?,`bloodGlucose` = ?,`loggedAt` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, VitalLogEntity value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getBpSystolic());
        stmt.bindLong(3, value.getBpDiastolic());
        stmt.bindLong(4, value.getHeartRate());
        stmt.bindDouble(5, value.getBloodGlucose());
        stmt.bindLong(6, value.getLoggedAt());
        if (value.getNotes() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getNotes());
        }
        stmt.bindLong(8, value.getId());
      }
    };
  }

  @Override
  public Object insertVitalLog(final VitalLogEntity log,
      final Continuation<? super Long> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          long _result = __insertionAdapterOfVitalLogEntity.insertAndReturnId(log);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object deleteVitalLog(final VitalLogEntity log,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfVitalLogEntity.handle(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object updateVitalLog(final VitalLogEntity log,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfVitalLogEntity.handle(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Flow<List<VitalLogEntity>> getAllVitalLogs() {
    final String _sql = "SELECT * FROM vital_logs ORDER BY loggedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"vital_logs"}, new Callable<List<VitalLogEntity>>() {
      @Override
      public List<VitalLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBpSystolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpSystolic");
          final int _cursorIndexOfBpDiastolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpDiastolic");
          final int _cursorIndexOfHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "heartRate");
          final int _cursorIndexOfBloodGlucose = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGlucose");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<VitalLogEntity> _result = new ArrayList<VitalLogEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final VitalLogEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpBpSystolic;
            _tmpBpSystolic = _cursor.getInt(_cursorIndexOfBpSystolic);
            final int _tmpBpDiastolic;
            _tmpBpDiastolic = _cursor.getInt(_cursorIndexOfBpDiastolic);
            final int _tmpHeartRate;
            _tmpHeartRate = _cursor.getInt(_cursorIndexOfHeartRate);
            final float _tmpBloodGlucose;
            _tmpBloodGlucose = _cursor.getFloat(_cursorIndexOfBloodGlucose);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new VitalLogEntity(_tmpId,_tmpBpSystolic,_tmpBpDiastolic,_tmpHeartRate,_tmpBloodGlucose,_tmpLoggedAt,_tmpNotes);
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
  public Flow<List<VitalLogEntity>> getVitalLogsSince(final long from) {
    final String _sql = "SELECT * FROM vital_logs WHERE loggedAt >= ? ORDER BY loggedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, from);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"vital_logs"}, new Callable<List<VitalLogEntity>>() {
      @Override
      public List<VitalLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBpSystolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpSystolic");
          final int _cursorIndexOfBpDiastolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpDiastolic");
          final int _cursorIndexOfHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "heartRate");
          final int _cursorIndexOfBloodGlucose = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGlucose");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<VitalLogEntity> _result = new ArrayList<VitalLogEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final VitalLogEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpBpSystolic;
            _tmpBpSystolic = _cursor.getInt(_cursorIndexOfBpSystolic);
            final int _tmpBpDiastolic;
            _tmpBpDiastolic = _cursor.getInt(_cursorIndexOfBpDiastolic);
            final int _tmpHeartRate;
            _tmpHeartRate = _cursor.getInt(_cursorIndexOfHeartRate);
            final float _tmpBloodGlucose;
            _tmpBloodGlucose = _cursor.getFloat(_cursorIndexOfBloodGlucose);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new VitalLogEntity(_tmpId,_tmpBpSystolic,_tmpBpDiastolic,_tmpHeartRate,_tmpBloodGlucose,_tmpLoggedAt,_tmpNotes);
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
  public Flow<List<VitalLogEntity>> getLast7DaysLogs() {
    final String _sql = "SELECT * FROM vital_logs ORDER BY loggedAt DESC LIMIT 7";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"vital_logs"}, new Callable<List<VitalLogEntity>>() {
      @Override
      public List<VitalLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBpSystolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpSystolic");
          final int _cursorIndexOfBpDiastolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpDiastolic");
          final int _cursorIndexOfHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "heartRate");
          final int _cursorIndexOfBloodGlucose = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGlucose");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<VitalLogEntity> _result = new ArrayList<VitalLogEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final VitalLogEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpBpSystolic;
            _tmpBpSystolic = _cursor.getInt(_cursorIndexOfBpSystolic);
            final int _tmpBpDiastolic;
            _tmpBpDiastolic = _cursor.getInt(_cursorIndexOfBpDiastolic);
            final int _tmpHeartRate;
            _tmpHeartRate = _cursor.getInt(_cursorIndexOfHeartRate);
            final float _tmpBloodGlucose;
            _tmpBloodGlucose = _cursor.getFloat(_cursorIndexOfBloodGlucose);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new VitalLogEntity(_tmpId,_tmpBpSystolic,_tmpBpDiastolic,_tmpHeartRate,_tmpBloodGlucose,_tmpLoggedAt,_tmpNotes);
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
  public Object getLogForDate(final long startOfDay, final long endOfDay,
      final Continuation<? super VitalLogEntity> continuation) {
    final String _sql = "SELECT * FROM vital_logs WHERE loggedAt >= ? AND loggedAt <= ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startOfDay);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endOfDay);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<VitalLogEntity>() {
      @Override
      public VitalLogEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBpSystolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpSystolic");
          final int _cursorIndexOfBpDiastolic = CursorUtil.getColumnIndexOrThrow(_cursor, "bpDiastolic");
          final int _cursorIndexOfHeartRate = CursorUtil.getColumnIndexOrThrow(_cursor, "heartRate");
          final int _cursorIndexOfBloodGlucose = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGlucose");
          final int _cursorIndexOfLoggedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "loggedAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final VitalLogEntity _result;
          if(_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpBpSystolic;
            _tmpBpSystolic = _cursor.getInt(_cursorIndexOfBpSystolic);
            final int _tmpBpDiastolic;
            _tmpBpDiastolic = _cursor.getInt(_cursorIndexOfBpDiastolic);
            final int _tmpHeartRate;
            _tmpHeartRate = _cursor.getInt(_cursorIndexOfHeartRate);
            final float _tmpBloodGlucose;
            _tmpBloodGlucose = _cursor.getFloat(_cursorIndexOfBloodGlucose);
            final long _tmpLoggedAt;
            _tmpLoggedAt = _cursor.getLong(_cursorIndexOfLoggedAt);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result = new VitalLogEntity(_tmpId,_tmpBpSystolic,_tmpBpDiastolic,_tmpHeartRate,_tmpBloodGlucose,_tmpLoggedAt,_tmpNotes);
          } else {
            _result = null;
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
}
