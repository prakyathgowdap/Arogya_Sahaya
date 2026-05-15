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
import com.arogyasahaya.data.entity.UserProfileEntity;
import java.lang.Boolean;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserProfileDao_Impl implements UserProfileDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserProfileEntity> __insertionAdapterOfUserProfileEntity;

  private final SharedSQLiteStatement __preparedStmtOfMarkOnboardingComplete;

  public UserProfileDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserProfileEntity = new EntityInsertionAdapter<UserProfileEntity>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `user_profile` (`id`,`name`,`age`,`gender`,`chronicConditions`,`emergencyContactName`,`emergencyContactPhone`,`bloodGroup`,`isOnboardingComplete`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, UserProfileEntity value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        stmt.bindLong(3, value.getAge());
        if (value.getGender() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getGender());
        }
        if (value.getChronicConditions() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getChronicConditions());
        }
        if (value.getEmergencyContactName() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getEmergencyContactName());
        }
        if (value.getEmergencyContactPhone() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getEmergencyContactPhone());
        }
        if (value.getBloodGroup() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getBloodGroup());
        }
        final int _tmp = value.isOnboardingComplete() ? 1 : 0;
        stmt.bindLong(9, _tmp);
      }
    };
    this.__preparedStmtOfMarkOnboardingComplete = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE user_profile SET isOnboardingComplete = 1 WHERE id = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertOrUpdateProfile(final UserProfileEntity profile,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserProfileEntity.insert(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object markOnboardingComplete(final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkOnboardingComplete.acquire();
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfMarkOnboardingComplete.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Flow<UserProfileEntity> getUserProfile() {
    final String _sql = "SELECT * FROM user_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"user_profile"}, new Callable<UserProfileEntity>() {
      @Override
      public UserProfileEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfChronicConditions = CursorUtil.getColumnIndexOrThrow(_cursor, "chronicConditions");
          final int _cursorIndexOfEmergencyContactName = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContactName");
          final int _cursorIndexOfEmergencyContactPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContactPhone");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfIsOnboardingComplete = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnboardingComplete");
          final UserProfileEntity _result;
          if(_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final String _tmpChronicConditions;
            if (_cursor.isNull(_cursorIndexOfChronicConditions)) {
              _tmpChronicConditions = null;
            } else {
              _tmpChronicConditions = _cursor.getString(_cursorIndexOfChronicConditions);
            }
            final String _tmpEmergencyContactName;
            if (_cursor.isNull(_cursorIndexOfEmergencyContactName)) {
              _tmpEmergencyContactName = null;
            } else {
              _tmpEmergencyContactName = _cursor.getString(_cursorIndexOfEmergencyContactName);
            }
            final String _tmpEmergencyContactPhone;
            if (_cursor.isNull(_cursorIndexOfEmergencyContactPhone)) {
              _tmpEmergencyContactPhone = null;
            } else {
              _tmpEmergencyContactPhone = _cursor.getString(_cursorIndexOfEmergencyContactPhone);
            }
            final String _tmpBloodGroup;
            if (_cursor.isNull(_cursorIndexOfBloodGroup)) {
              _tmpBloodGroup = null;
            } else {
              _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            }
            final boolean _tmpIsOnboardingComplete;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsOnboardingComplete);
            _tmpIsOnboardingComplete = _tmp != 0;
            _result = new UserProfileEntity(_tmpId,_tmpName,_tmpAge,_tmpGender,_tmpChronicConditions,_tmpEmergencyContactName,_tmpEmergencyContactPhone,_tmpBloodGroup,_tmpIsOnboardingComplete);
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

  @Override
  public Object getUserProfileOnce(final Continuation<? super UserProfileEntity> continuation) {
    final String _sql = "SELECT * FROM user_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserProfileEntity>() {
      @Override
      public UserProfileEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfChronicConditions = CursorUtil.getColumnIndexOrThrow(_cursor, "chronicConditions");
          final int _cursorIndexOfEmergencyContactName = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContactName");
          final int _cursorIndexOfEmergencyContactPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyContactPhone");
          final int _cursorIndexOfBloodGroup = CursorUtil.getColumnIndexOrThrow(_cursor, "bloodGroup");
          final int _cursorIndexOfIsOnboardingComplete = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnboardingComplete");
          final UserProfileEntity _result;
          if(_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final String _tmpGender;
            if (_cursor.isNull(_cursorIndexOfGender)) {
              _tmpGender = null;
            } else {
              _tmpGender = _cursor.getString(_cursorIndexOfGender);
            }
            final String _tmpChronicConditions;
            if (_cursor.isNull(_cursorIndexOfChronicConditions)) {
              _tmpChronicConditions = null;
            } else {
              _tmpChronicConditions = _cursor.getString(_cursorIndexOfChronicConditions);
            }
            final String _tmpEmergencyContactName;
            if (_cursor.isNull(_cursorIndexOfEmergencyContactName)) {
              _tmpEmergencyContactName = null;
            } else {
              _tmpEmergencyContactName = _cursor.getString(_cursorIndexOfEmergencyContactName);
            }
            final String _tmpEmergencyContactPhone;
            if (_cursor.isNull(_cursorIndexOfEmergencyContactPhone)) {
              _tmpEmergencyContactPhone = null;
            } else {
              _tmpEmergencyContactPhone = _cursor.getString(_cursorIndexOfEmergencyContactPhone);
            }
            final String _tmpBloodGroup;
            if (_cursor.isNull(_cursorIndexOfBloodGroup)) {
              _tmpBloodGroup = null;
            } else {
              _tmpBloodGroup = _cursor.getString(_cursorIndexOfBloodGroup);
            }
            final boolean _tmpIsOnboardingComplete;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsOnboardingComplete);
            _tmpIsOnboardingComplete = _tmp != 0;
            _result = new UserProfileEntity(_tmpId,_tmpName,_tmpAge,_tmpGender,_tmpChronicConditions,_tmpEmergencyContactName,_tmpEmergencyContactPhone,_tmpBloodGroup,_tmpIsOnboardingComplete);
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

  @Override
  public Object isOnboardingComplete(final Continuation<? super Boolean> continuation) {
    final String _sql = "SELECT isOnboardingComplete FROM user_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Boolean>() {
      @Override
      public Boolean call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Boolean _result;
          if(_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp == null ? null : _tmp != 0;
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
