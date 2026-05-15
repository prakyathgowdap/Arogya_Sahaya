package com.arogyasahaya.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.arogyasahaya.data.entity.MedicineEntity;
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
public final class MedicineDao_Impl implements MedicineDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MedicineEntity> __insertionAdapterOfMedicineEntity;

  private final EntityDeletionOrUpdateAdapter<MedicineEntity> __deletionAdapterOfMedicineEntity;

  private final EntityDeletionOrUpdateAdapter<MedicineEntity> __updateAdapterOfMedicineEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMedicineById;

  private final SharedSQLiteStatement __preparedStmtOfSetMedicineActive;

  public MedicineDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMedicineEntity = new EntityInsertionAdapter<MedicineEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `medicines` (`id`,`name`,`dosage`,`isMorning`,`isAfternoon`,`isNight`,`morningTime`,`afternoonTime`,`nightTime`,`isActive`,`startDate`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MedicineEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        if (value.getDosage() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDosage());
        }
        final int _tmp = value.isMorning() ? 1 : 0;
        stmt.bindLong(4, _tmp);
        final int _tmp_1 = value.isAfternoon() ? 1 : 0;
        stmt.bindLong(5, _tmp_1);
        final int _tmp_2 = value.isNight() ? 1 : 0;
        stmt.bindLong(6, _tmp_2);
        if (value.getMorningTime() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getMorningTime());
        }
        if (value.getAfternoonTime() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getAfternoonTime());
        }
        if (value.getNightTime() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getNightTime());
        }
        final int _tmp_3 = value.isActive() ? 1 : 0;
        stmt.bindLong(10, _tmp_3);
        stmt.bindLong(11, value.getStartDate());
        if (value.getNotes() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getNotes());
        }
      }
    };
    this.__deletionAdapterOfMedicineEntity = new EntityDeletionOrUpdateAdapter<MedicineEntity>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `medicines` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MedicineEntity value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfMedicineEntity = new EntityDeletionOrUpdateAdapter<MedicineEntity>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `medicines` SET `id` = ?,`name` = ?,`dosage` = ?,`isMorning` = ?,`isAfternoon` = ?,`isNight` = ?,`morningTime` = ?,`afternoonTime` = ?,`nightTime` = ?,`isActive` = ?,`startDate` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, MedicineEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        if (value.getDosage() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDosage());
        }
        final int _tmp = value.isMorning() ? 1 : 0;
        stmt.bindLong(4, _tmp);
        final int _tmp_1 = value.isAfternoon() ? 1 : 0;
        stmt.bindLong(5, _tmp_1);
        final int _tmp_2 = value.isNight() ? 1 : 0;
        stmt.bindLong(6, _tmp_2);
        if (value.getMorningTime() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getMorningTime());
        }
        if (value.getAfternoonTime() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getAfternoonTime());
        }
        if (value.getNightTime() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getNightTime());
        }
        final int _tmp_3 = value.isActive() ? 1 : 0;
        stmt.bindLong(10, _tmp_3);
        stmt.bindLong(11, value.getStartDate());
        if (value.getNotes() == null) {
          stmt.bindNull(12);
        } else {
          stmt.bindString(12, value.getNotes());
        }
        stmt.bindLong(13, value.getId());
      }
    };
    this.__preparedStmtOfDeleteMedicineById = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM medicines WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetMedicineActive = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE medicines SET isActive = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertMedicine(final MedicineEntity medicine,
      final Continuation<? super Long> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          long _result = __insertionAdapterOfMedicineEntity.insertAndReturnId(medicine);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object deleteMedicine(final MedicineEntity medicine,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfMedicineEntity.handle(medicine);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object updateMedicine(final MedicineEntity medicine,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfMedicineEntity.handle(medicine);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object deleteMedicineById(final int id, final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMedicineById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfDeleteMedicineById.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Object setMedicineActive(final int id, final boolean isActive,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetMedicineActive.acquire();
        int _argIndex = 1;
        final int _tmp = isActive ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfSetMedicineActive.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Flow<List<MedicineEntity>> getAllActiveMedicines() {
    final String _sql = "SELECT * FROM medicines WHERE isActive = 1 ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"medicines"}, new Callable<List<MedicineEntity>>() {
      @Override
      public List<MedicineEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDosage = CursorUtil.getColumnIndexOrThrow(_cursor, "dosage");
          final int _cursorIndexOfIsMorning = CursorUtil.getColumnIndexOrThrow(_cursor, "isMorning");
          final int _cursorIndexOfIsAfternoon = CursorUtil.getColumnIndexOrThrow(_cursor, "isAfternoon");
          final int _cursorIndexOfIsNight = CursorUtil.getColumnIndexOrThrow(_cursor, "isNight");
          final int _cursorIndexOfMorningTime = CursorUtil.getColumnIndexOrThrow(_cursor, "morningTime");
          final int _cursorIndexOfAfternoonTime = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonTime");
          final int _cursorIndexOfNightTime = CursorUtil.getColumnIndexOrThrow(_cursor, "nightTime");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<MedicineEntity> _result = new ArrayList<MedicineEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final MedicineEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDosage;
            if (_cursor.isNull(_cursorIndexOfDosage)) {
              _tmpDosage = null;
            } else {
              _tmpDosage = _cursor.getString(_cursorIndexOfDosage);
            }
            final boolean _tmpIsMorning;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsMorning);
            _tmpIsMorning = _tmp != 0;
            final boolean _tmpIsAfternoon;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsAfternoon);
            _tmpIsAfternoon = _tmp_1 != 0;
            final boolean _tmpIsNight;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsNight);
            _tmpIsNight = _tmp_2 != 0;
            final String _tmpMorningTime;
            if (_cursor.isNull(_cursorIndexOfMorningTime)) {
              _tmpMorningTime = null;
            } else {
              _tmpMorningTime = _cursor.getString(_cursorIndexOfMorningTime);
            }
            final String _tmpAfternoonTime;
            if (_cursor.isNull(_cursorIndexOfAfternoonTime)) {
              _tmpAfternoonTime = null;
            } else {
              _tmpAfternoonTime = _cursor.getString(_cursorIndexOfAfternoonTime);
            }
            final String _tmpNightTime;
            if (_cursor.isNull(_cursorIndexOfNightTime)) {
              _tmpNightTime = null;
            } else {
              _tmpNightTime = _cursor.getString(_cursorIndexOfNightTime);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new MedicineEntity(_tmpId,_tmpName,_tmpDosage,_tmpIsMorning,_tmpIsAfternoon,_tmpIsNight,_tmpMorningTime,_tmpAfternoonTime,_tmpNightTime,_tmpIsActive,_tmpStartDate,_tmpNotes);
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
  public Flow<List<MedicineEntity>> getAllMedicines() {
    final String _sql = "SELECT * FROM medicines ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"medicines"}, new Callable<List<MedicineEntity>>() {
      @Override
      public List<MedicineEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDosage = CursorUtil.getColumnIndexOrThrow(_cursor, "dosage");
          final int _cursorIndexOfIsMorning = CursorUtil.getColumnIndexOrThrow(_cursor, "isMorning");
          final int _cursorIndexOfIsAfternoon = CursorUtil.getColumnIndexOrThrow(_cursor, "isAfternoon");
          final int _cursorIndexOfIsNight = CursorUtil.getColumnIndexOrThrow(_cursor, "isNight");
          final int _cursorIndexOfMorningTime = CursorUtil.getColumnIndexOrThrow(_cursor, "morningTime");
          final int _cursorIndexOfAfternoonTime = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonTime");
          final int _cursorIndexOfNightTime = CursorUtil.getColumnIndexOrThrow(_cursor, "nightTime");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<MedicineEntity> _result = new ArrayList<MedicineEntity>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final MedicineEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDosage;
            if (_cursor.isNull(_cursorIndexOfDosage)) {
              _tmpDosage = null;
            } else {
              _tmpDosage = _cursor.getString(_cursorIndexOfDosage);
            }
            final boolean _tmpIsMorning;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsMorning);
            _tmpIsMorning = _tmp != 0;
            final boolean _tmpIsAfternoon;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsAfternoon);
            _tmpIsAfternoon = _tmp_1 != 0;
            final boolean _tmpIsNight;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsNight);
            _tmpIsNight = _tmp_2 != 0;
            final String _tmpMorningTime;
            if (_cursor.isNull(_cursorIndexOfMorningTime)) {
              _tmpMorningTime = null;
            } else {
              _tmpMorningTime = _cursor.getString(_cursorIndexOfMorningTime);
            }
            final String _tmpAfternoonTime;
            if (_cursor.isNull(_cursorIndexOfAfternoonTime)) {
              _tmpAfternoonTime = null;
            } else {
              _tmpAfternoonTime = _cursor.getString(_cursorIndexOfAfternoonTime);
            }
            final String _tmpNightTime;
            if (_cursor.isNull(_cursorIndexOfNightTime)) {
              _tmpNightTime = null;
            } else {
              _tmpNightTime = _cursor.getString(_cursorIndexOfNightTime);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new MedicineEntity(_tmpId,_tmpName,_tmpDosage,_tmpIsMorning,_tmpIsAfternoon,_tmpIsNight,_tmpMorningTime,_tmpAfternoonTime,_tmpNightTime,_tmpIsActive,_tmpStartDate,_tmpNotes);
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
  public Object getMedicineById(final int id,
      final Continuation<? super MedicineEntity> continuation) {
    final String _sql = "SELECT * FROM medicines WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<MedicineEntity>() {
      @Override
      public MedicineEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDosage = CursorUtil.getColumnIndexOrThrow(_cursor, "dosage");
          final int _cursorIndexOfIsMorning = CursorUtil.getColumnIndexOrThrow(_cursor, "isMorning");
          final int _cursorIndexOfIsAfternoon = CursorUtil.getColumnIndexOrThrow(_cursor, "isAfternoon");
          final int _cursorIndexOfIsNight = CursorUtil.getColumnIndexOrThrow(_cursor, "isNight");
          final int _cursorIndexOfMorningTime = CursorUtil.getColumnIndexOrThrow(_cursor, "morningTime");
          final int _cursorIndexOfAfternoonTime = CursorUtil.getColumnIndexOrThrow(_cursor, "afternoonTime");
          final int _cursorIndexOfNightTime = CursorUtil.getColumnIndexOrThrow(_cursor, "nightTime");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final MedicineEntity _result;
          if(_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDosage;
            if (_cursor.isNull(_cursorIndexOfDosage)) {
              _tmpDosage = null;
            } else {
              _tmpDosage = _cursor.getString(_cursorIndexOfDosage);
            }
            final boolean _tmpIsMorning;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsMorning);
            _tmpIsMorning = _tmp != 0;
            final boolean _tmpIsAfternoon;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsAfternoon);
            _tmpIsAfternoon = _tmp_1 != 0;
            final boolean _tmpIsNight;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsNight);
            _tmpIsNight = _tmp_2 != 0;
            final String _tmpMorningTime;
            if (_cursor.isNull(_cursorIndexOfMorningTime)) {
              _tmpMorningTime = null;
            } else {
              _tmpMorningTime = _cursor.getString(_cursorIndexOfMorningTime);
            }
            final String _tmpAfternoonTime;
            if (_cursor.isNull(_cursorIndexOfAfternoonTime)) {
              _tmpAfternoonTime = null;
            } else {
              _tmpAfternoonTime = _cursor.getString(_cursorIndexOfAfternoonTime);
            }
            final String _tmpNightTime;
            if (_cursor.isNull(_cursorIndexOfNightTime)) {
              _tmpNightTime = null;
            } else {
              _tmpNightTime = _cursor.getString(_cursorIndexOfNightTime);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result = new MedicineEntity(_tmpId,_tmpName,_tmpDosage,_tmpIsMorning,_tmpIsAfternoon,_tmpIsNight,_tmpMorningTime,_tmpAfternoonTime,_tmpNightTime,_tmpIsActive,_tmpStartDate,_tmpNotes);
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
