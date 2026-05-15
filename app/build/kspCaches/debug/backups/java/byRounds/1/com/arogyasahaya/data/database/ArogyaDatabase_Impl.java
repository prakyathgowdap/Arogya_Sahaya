package com.arogyasahaya.data.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomOpenHelper.Delegate;
import androidx.room.RoomOpenHelper.ValidationResult;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.room.util.TableInfo.Column;
import androidx.room.util.TableInfo.ForeignKey;
import androidx.room.util.TableInfo.Index;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Callback;
import androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration;
import com.arogyasahaya.data.dao.AshaEventDao;
import com.arogyasahaya.data.dao.AshaEventDao_Impl;
import com.arogyasahaya.data.dao.MedicineDao;
import com.arogyasahaya.data.dao.MedicineDao_Impl;
import com.arogyasahaya.data.dao.MedicineDoseLogDao;
import com.arogyasahaya.data.dao.MedicineDoseLogDao_Impl;
import com.arogyasahaya.data.dao.UserProfileDao;
import com.arogyasahaya.data.dao.UserProfileDao_Impl;
import com.arogyasahaya.data.dao.VitalLogDao;
import com.arogyasahaya.data.dao.VitalLogDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ArogyaDatabase_Impl extends ArogyaDatabase {
  private volatile MedicineDao _medicineDao;

  private volatile MedicineDoseLogDao _medicineDoseLogDao;

  private volatile VitalLogDao _vitalLogDao;

  private volatile UserProfileDao _userProfileDao;

  private volatile AshaEventDao _ashaEventDao;

  @Override
  protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("CREATE TABLE IF NOT EXISTS `medicines` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `dosage` TEXT NOT NULL, `isMorning` INTEGER NOT NULL, `isAfternoon` INTEGER NOT NULL, `isNight` INTEGER NOT NULL, `morningTime` TEXT NOT NULL, `afternoonTime` TEXT NOT NULL, `nightTime` TEXT NOT NULL, `isActive` INTEGER NOT NULL, `startDate` INTEGER NOT NULL, `notes` TEXT NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `medicine_dose_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `medicineId` INTEGER NOT NULL, `medicineName` TEXT NOT NULL, `slot` TEXT NOT NULL, `scheduledTime` INTEGER NOT NULL, `loggedAt` INTEGER NOT NULL, `status` TEXT NOT NULL, FOREIGN KEY(`medicineId`) REFERENCES `medicines`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        _db.execSQL("CREATE INDEX IF NOT EXISTS `index_medicine_dose_logs_medicineId` ON `medicine_dose_logs` (`medicineId`)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `vital_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `bpSystolic` INTEGER NOT NULL, `bpDiastolic` INTEGER NOT NULL, `heartRate` INTEGER NOT NULL, `bloodGlucose` REAL NOT NULL, `loggedAt` INTEGER NOT NULL, `notes` TEXT NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `user_profile` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `age` INTEGER NOT NULL, `gender` TEXT NOT NULL, `chronicConditions` TEXT NOT NULL, `emergencyContactName` TEXT NOT NULL, `emergencyContactPhone` TEXT NOT NULL, `bloodGroup` TEXT NOT NULL, `isOnboardingComplete` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        _db.execSQL("CREATE TABLE IF NOT EXISTS `asha_events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `eventDate` INTEGER NOT NULL, `location` TEXT NOT NULL, `eventType` TEXT NOT NULL, `isSimulated` INTEGER NOT NULL)");
        _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9baaf174c1a2b7a3bc34981f9c52e9f8')");
      }

      @Override
      public void dropAllTables(SupportSQLiteDatabase _db) {
        _db.execSQL("DROP TABLE IF EXISTS `medicines`");
        _db.execSQL("DROP TABLE IF EXISTS `medicine_dose_logs`");
        _db.execSQL("DROP TABLE IF EXISTS `vital_logs`");
        _db.execSQL("DROP TABLE IF EXISTS `user_profile`");
        _db.execSQL("DROP TABLE IF EXISTS `asha_events`");
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onDestructiveMigration(_db);
          }
        }
      }

      @Override
      public void onCreate(SupportSQLiteDatabase _db) {
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onCreate(_db);
          }
        }
      }

      @Override
      public void onOpen(SupportSQLiteDatabase _db) {
        mDatabase = _db;
        _db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(_db);
        if (mCallbacks != null) {
          for (int _i = 0, _size = mCallbacks.size(); _i < _size; _i++) {
            mCallbacks.get(_i).onOpen(_db);
          }
        }
      }

      @Override
      public void onPreMigrate(SupportSQLiteDatabase _db) {
        DBUtil.dropFtsSyncTriggers(_db);
      }

      @Override
      public void onPostMigrate(SupportSQLiteDatabase _db) {
      }

      @Override
      public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
        final HashMap<String, TableInfo.Column> _columnsMedicines = new HashMap<String, TableInfo.Column>(12);
        _columnsMedicines.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("dosage", new TableInfo.Column("dosage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("isMorning", new TableInfo.Column("isMorning", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("isAfternoon", new TableInfo.Column("isAfternoon", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("isNight", new TableInfo.Column("isNight", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("morningTime", new TableInfo.Column("morningTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("afternoonTime", new TableInfo.Column("afternoonTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("nightTime", new TableInfo.Column("nightTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicines.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMedicines = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMedicines = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMedicines = new TableInfo("medicines", _columnsMedicines, _foreignKeysMedicines, _indicesMedicines);
        final TableInfo _existingMedicines = TableInfo.read(_db, "medicines");
        if (! _infoMedicines.equals(_existingMedicines)) {
          return new RoomOpenHelper.ValidationResult(false, "medicines(com.arogyasahaya.data.entity.MedicineEntity).\n"
                  + " Expected:\n" + _infoMedicines + "\n"
                  + " Found:\n" + _existingMedicines);
        }
        final HashMap<String, TableInfo.Column> _columnsMedicineDoseLogs = new HashMap<String, TableInfo.Column>(7);
        _columnsMedicineDoseLogs.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicineDoseLogs.put("medicineId", new TableInfo.Column("medicineId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicineDoseLogs.put("medicineName", new TableInfo.Column("medicineName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicineDoseLogs.put("slot", new TableInfo.Column("slot", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicineDoseLogs.put("scheduledTime", new TableInfo.Column("scheduledTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicineDoseLogs.put("loggedAt", new TableInfo.Column("loggedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicineDoseLogs.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMedicineDoseLogs = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysMedicineDoseLogs.add(new TableInfo.ForeignKey("medicines", "CASCADE", "NO ACTION",Arrays.asList("medicineId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesMedicineDoseLogs = new HashSet<TableInfo.Index>(1);
        _indicesMedicineDoseLogs.add(new TableInfo.Index("index_medicine_dose_logs_medicineId", false, Arrays.asList("medicineId"), Arrays.asList("ASC")));
        final TableInfo _infoMedicineDoseLogs = new TableInfo("medicine_dose_logs", _columnsMedicineDoseLogs, _foreignKeysMedicineDoseLogs, _indicesMedicineDoseLogs);
        final TableInfo _existingMedicineDoseLogs = TableInfo.read(_db, "medicine_dose_logs");
        if (! _infoMedicineDoseLogs.equals(_existingMedicineDoseLogs)) {
          return new RoomOpenHelper.ValidationResult(false, "medicine_dose_logs(com.arogyasahaya.data.entity.MedicineDoseLogEntity).\n"
                  + " Expected:\n" + _infoMedicineDoseLogs + "\n"
                  + " Found:\n" + _existingMedicineDoseLogs);
        }
        final HashMap<String, TableInfo.Column> _columnsVitalLogs = new HashMap<String, TableInfo.Column>(7);
        _columnsVitalLogs.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalLogs.put("bpSystolic", new TableInfo.Column("bpSystolic", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalLogs.put("bpDiastolic", new TableInfo.Column("bpDiastolic", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalLogs.put("heartRate", new TableInfo.Column("heartRate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalLogs.put("bloodGlucose", new TableInfo.Column("bloodGlucose", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalLogs.put("loggedAt", new TableInfo.Column("loggedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalLogs.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVitalLogs = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesVitalLogs = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoVitalLogs = new TableInfo("vital_logs", _columnsVitalLogs, _foreignKeysVitalLogs, _indicesVitalLogs);
        final TableInfo _existingVitalLogs = TableInfo.read(_db, "vital_logs");
        if (! _infoVitalLogs.equals(_existingVitalLogs)) {
          return new RoomOpenHelper.ValidationResult(false, "vital_logs(com.arogyasahaya.data.entity.VitalLogEntity).\n"
                  + " Expected:\n" + _infoVitalLogs + "\n"
                  + " Found:\n" + _existingVitalLogs);
        }
        final HashMap<String, TableInfo.Column> _columnsUserProfile = new HashMap<String, TableInfo.Column>(9);
        _columnsUserProfile.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("age", new TableInfo.Column("age", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("gender", new TableInfo.Column("gender", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("chronicConditions", new TableInfo.Column("chronicConditions", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("emergencyContactName", new TableInfo.Column("emergencyContactName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("emergencyContactPhone", new TableInfo.Column("emergencyContactPhone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("bloodGroup", new TableInfo.Column("bloodGroup", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("isOnboardingComplete", new TableInfo.Column("isOnboardingComplete", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserProfile = new TableInfo("user_profile", _columnsUserProfile, _foreignKeysUserProfile, _indicesUserProfile);
        final TableInfo _existingUserProfile = TableInfo.read(_db, "user_profile");
        if (! _infoUserProfile.equals(_existingUserProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "user_profile(com.arogyasahaya.data.entity.UserProfileEntity).\n"
                  + " Expected:\n" + _infoUserProfile + "\n"
                  + " Found:\n" + _existingUserProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsAshaEvents = new HashMap<String, TableInfo.Column>(7);
        _columnsAshaEvents.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAshaEvents.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAshaEvents.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAshaEvents.put("eventDate", new TableInfo.Column("eventDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAshaEvents.put("location", new TableInfo.Column("location", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAshaEvents.put("eventType", new TableInfo.Column("eventType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAshaEvents.put("isSimulated", new TableInfo.Column("isSimulated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAshaEvents = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAshaEvents = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAshaEvents = new TableInfo("asha_events", _columnsAshaEvents, _foreignKeysAshaEvents, _indicesAshaEvents);
        final TableInfo _existingAshaEvents = TableInfo.read(_db, "asha_events");
        if (! _infoAshaEvents.equals(_existingAshaEvents)) {
          return new RoomOpenHelper.ValidationResult(false, "asha_events(com.arogyasahaya.data.entity.AshaEventEntity).\n"
                  + " Expected:\n" + _infoAshaEvents + "\n"
                  + " Found:\n" + _existingAshaEvents);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "9baaf174c1a2b7a3bc34981f9c52e9f8", "d44a673329c0a35c59bf98fd6a3c7e34");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(configuration.context)
        .name(configuration.name)
        .callback(_openCallback)
        .build();
    final SupportSQLiteOpenHelper _helper = configuration.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "medicines","medicine_dose_logs","vital_logs","user_profile","asha_events");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `medicines`");
      _db.execSQL("DELETE FROM `medicine_dose_logs`");
      _db.execSQL("DELETE FROM `vital_logs`");
      _db.execSQL("DELETE FROM `user_profile`");
      _db.execSQL("DELETE FROM `asha_events`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(MedicineDao.class, MedicineDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MedicineDoseLogDao.class, MedicineDoseLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(VitalLogDao.class, VitalLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserProfileDao.class, UserProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AshaEventDao.class, AshaEventDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  public List<Migration> getAutoMigrations(
      @NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
    return Arrays.asList();
  }

  @Override
  public MedicineDao medicineDao() {
    if (_medicineDao != null) {
      return _medicineDao;
    } else {
      synchronized(this) {
        if(_medicineDao == null) {
          _medicineDao = new MedicineDao_Impl(this);
        }
        return _medicineDao;
      }
    }
  }

  @Override
  public MedicineDoseLogDao medicineDoseLogDao() {
    if (_medicineDoseLogDao != null) {
      return _medicineDoseLogDao;
    } else {
      synchronized(this) {
        if(_medicineDoseLogDao == null) {
          _medicineDoseLogDao = new MedicineDoseLogDao_Impl(this);
        }
        return _medicineDoseLogDao;
      }
    }
  }

  @Override
  public VitalLogDao vitalLogDao() {
    if (_vitalLogDao != null) {
      return _vitalLogDao;
    } else {
      synchronized(this) {
        if(_vitalLogDao == null) {
          _vitalLogDao = new VitalLogDao_Impl(this);
        }
        return _vitalLogDao;
      }
    }
  }

  @Override
  public UserProfileDao userProfileDao() {
    if (_userProfileDao != null) {
      return _userProfileDao;
    } else {
      synchronized(this) {
        if(_userProfileDao == null) {
          _userProfileDao = new UserProfileDao_Impl(this);
        }
        return _userProfileDao;
      }
    }
  }

  @Override
  public AshaEventDao ashaEventDao() {
    if (_ashaEventDao != null) {
      return _ashaEventDao;
    } else {
      synchronized(this) {
        if(_ashaEventDao == null) {
          _ashaEventDao = new AshaEventDao_Impl(this);
        }
        return _ashaEventDao;
      }
    }
  }
}
