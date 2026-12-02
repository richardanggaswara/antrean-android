package com.example.antrean.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AntreanDatabase_Impl extends AntreanDatabase {
  private volatile AntreanDao _antreanDao;

  private volatile BookingDao _bookingDao;

  private volatile LoginDao _loginDao;

  private volatile LoginCustomerDao _loginCustomerDao;

  private volatile PerusahaanDao _perusahaanDao;

  private volatile LoketDao _loketDao;

  private volatile CustomerDao _customerDao;

  private volatile PegawaiDao _pegawaiDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(7) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `antrean` (`id_antrean` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nomor_antrean` TEXT NOT NULL, `id_perusahaan` TEXT NOT NULL, `id_booking` TEXT NOT NULL, `sisa_antrean` INTEGER NOT NULL, `id_loket` TEXT NOT NULL, `qr_code` TEXT NOT NULL, `estimasi_waktu` TEXT NOT NULL, `tanggal_waktu` TEXT NOT NULL, `batalkan` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `booking` (`id_booking` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `check_in` TEXT NOT NULL, `check_out` TEXT NOT NULL, `price` REAL NOT NULL, `id_customer` TEXT NOT NULL, `subject_note` TEXT NOT NULL, `service` TEXT NOT NULL, `id_perusahaan` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `login_pegawai` (`id_login` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id_pegawai` TEXT NOT NULL, `id_perusahaan` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `login_customer` (`id_login_customer` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id_customer` TEXT NOT NULL, `id_perusahaan` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `perusahaan` (`id_perusahaan` TEXT NOT NULL, `nama_perusahaan` TEXT NOT NULL, `tipe_perusahaan` TEXT NOT NULL, `telp_perusahaan` TEXT NOT NULL, `email_perusahaan` TEXT NOT NULL, `service_perusahaan` TEXT NOT NULL, PRIMARY KEY(`id_perusahaan`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `loket` (`id_loket` TEXT NOT NULL, `nomor_loket` TEXT NOT NULL, `id_pegawai` TEXT NOT NULL, `open_status` INTEGER NOT NULL, PRIMARY KEY(`id_loket`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `customer` (`id_customer` TEXT NOT NULL, `nama_customer` TEXT NOT NULL, `alamat_customer` TEXT NOT NULL, `phone_customer` TEXT NOT NULL, `email_customer` TEXT NOT NULL, `password_customer` TEXT NOT NULL, PRIMARY KEY(`id_customer`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `pegawai` (`id_pegawai` TEXT NOT NULL, `nama_pegawai` TEXT NOT NULL, `alamat_pegawai` TEXT NOT NULL, `phone_pegawai` TEXT NOT NULL, `email_pegawai` TEXT NOT NULL, `password_pegawai` TEXT NOT NULL, `jabatan_pegawai` TEXT NOT NULL, PRIMARY KEY(`id_pegawai`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dbbfc541490d123435cbdc7f54d64183')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `antrean`");
        db.execSQL("DROP TABLE IF EXISTS `booking`");
        db.execSQL("DROP TABLE IF EXISTS `login_pegawai`");
        db.execSQL("DROP TABLE IF EXISTS `login_customer`");
        db.execSQL("DROP TABLE IF EXISTS `perusahaan`");
        db.execSQL("DROP TABLE IF EXISTS `loket`");
        db.execSQL("DROP TABLE IF EXISTS `customer`");
        db.execSQL("DROP TABLE IF EXISTS `pegawai`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsAntrean = new HashMap<String, TableInfo.Column>(10);
        _columnsAntrean.put("id_antrean", new TableInfo.Column("id_antrean", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("nomor_antrean", new TableInfo.Column("nomor_antrean", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("id_perusahaan", new TableInfo.Column("id_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("id_booking", new TableInfo.Column("id_booking", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("sisa_antrean", new TableInfo.Column("sisa_antrean", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("id_loket", new TableInfo.Column("id_loket", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("qr_code", new TableInfo.Column("qr_code", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("estimasi_waktu", new TableInfo.Column("estimasi_waktu", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("tanggal_waktu", new TableInfo.Column("tanggal_waktu", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAntrean.put("batalkan", new TableInfo.Column("batalkan", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAntrean = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAntrean = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAntrean = new TableInfo("antrean", _columnsAntrean, _foreignKeysAntrean, _indicesAntrean);
        final TableInfo _existingAntrean = TableInfo.read(db, "antrean");
        if (!_infoAntrean.equals(_existingAntrean)) {
          return new RoomOpenHelper.ValidationResult(false, "antrean(com.example.antrean.data.Antrean).\n"
                  + " Expected:\n" + _infoAntrean + "\n"
                  + " Found:\n" + _existingAntrean);
        }
        final HashMap<String, TableInfo.Column> _columnsBooking = new HashMap<String, TableInfo.Column>(8);
        _columnsBooking.put("id_booking", new TableInfo.Column("id_booking", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBooking.put("check_in", new TableInfo.Column("check_in", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBooking.put("check_out", new TableInfo.Column("check_out", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBooking.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBooking.put("id_customer", new TableInfo.Column("id_customer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBooking.put("subject_note", new TableInfo.Column("subject_note", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBooking.put("service", new TableInfo.Column("service", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBooking.put("id_perusahaan", new TableInfo.Column("id_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBooking = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBooking = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBooking = new TableInfo("booking", _columnsBooking, _foreignKeysBooking, _indicesBooking);
        final TableInfo _existingBooking = TableInfo.read(db, "booking");
        if (!_infoBooking.equals(_existingBooking)) {
          return new RoomOpenHelper.ValidationResult(false, "booking(com.example.antrean.data.Booking).\n"
                  + " Expected:\n" + _infoBooking + "\n"
                  + " Found:\n" + _existingBooking);
        }
        final HashMap<String, TableInfo.Column> _columnsLoginPegawai = new HashMap<String, TableInfo.Column>(3);
        _columnsLoginPegawai.put("id_login", new TableInfo.Column("id_login", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLoginPegawai.put("id_pegawai", new TableInfo.Column("id_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLoginPegawai.put("id_perusahaan", new TableInfo.Column("id_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLoginPegawai = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLoginPegawai = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLoginPegawai = new TableInfo("login_pegawai", _columnsLoginPegawai, _foreignKeysLoginPegawai, _indicesLoginPegawai);
        final TableInfo _existingLoginPegawai = TableInfo.read(db, "login_pegawai");
        if (!_infoLoginPegawai.equals(_existingLoginPegawai)) {
          return new RoomOpenHelper.ValidationResult(false, "login_pegawai(com.example.antrean.data.Login).\n"
                  + " Expected:\n" + _infoLoginPegawai + "\n"
                  + " Found:\n" + _existingLoginPegawai);
        }
        final HashMap<String, TableInfo.Column> _columnsLoginCustomer = new HashMap<String, TableInfo.Column>(3);
        _columnsLoginCustomer.put("id_login_customer", new TableInfo.Column("id_login_customer", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLoginCustomer.put("id_customer", new TableInfo.Column("id_customer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLoginCustomer.put("id_perusahaan", new TableInfo.Column("id_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLoginCustomer = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLoginCustomer = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLoginCustomer = new TableInfo("login_customer", _columnsLoginCustomer, _foreignKeysLoginCustomer, _indicesLoginCustomer);
        final TableInfo _existingLoginCustomer = TableInfo.read(db, "login_customer");
        if (!_infoLoginCustomer.equals(_existingLoginCustomer)) {
          return new RoomOpenHelper.ValidationResult(false, "login_customer(com.example.antrean.data.LoginCustomer).\n"
                  + " Expected:\n" + _infoLoginCustomer + "\n"
                  + " Found:\n" + _existingLoginCustomer);
        }
        final HashMap<String, TableInfo.Column> _columnsPerusahaan = new HashMap<String, TableInfo.Column>(6);
        _columnsPerusahaan.put("id_perusahaan", new TableInfo.Column("id_perusahaan", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerusahaan.put("nama_perusahaan", new TableInfo.Column("nama_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerusahaan.put("tipe_perusahaan", new TableInfo.Column("tipe_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerusahaan.put("telp_perusahaan", new TableInfo.Column("telp_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerusahaan.put("email_perusahaan", new TableInfo.Column("email_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerusahaan.put("service_perusahaan", new TableInfo.Column("service_perusahaan", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPerusahaan = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPerusahaan = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPerusahaan = new TableInfo("perusahaan", _columnsPerusahaan, _foreignKeysPerusahaan, _indicesPerusahaan);
        final TableInfo _existingPerusahaan = TableInfo.read(db, "perusahaan");
        if (!_infoPerusahaan.equals(_existingPerusahaan)) {
          return new RoomOpenHelper.ValidationResult(false, "perusahaan(com.example.antrean.data.Perusahaan).\n"
                  + " Expected:\n" + _infoPerusahaan + "\n"
                  + " Found:\n" + _existingPerusahaan);
        }
        final HashMap<String, TableInfo.Column> _columnsLoket = new HashMap<String, TableInfo.Column>(4);
        _columnsLoket.put("id_loket", new TableInfo.Column("id_loket", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLoket.put("nomor_loket", new TableInfo.Column("nomor_loket", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLoket.put("id_pegawai", new TableInfo.Column("id_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLoket.put("open_status", new TableInfo.Column("open_status", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLoket = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLoket = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLoket = new TableInfo("loket", _columnsLoket, _foreignKeysLoket, _indicesLoket);
        final TableInfo _existingLoket = TableInfo.read(db, "loket");
        if (!_infoLoket.equals(_existingLoket)) {
          return new RoomOpenHelper.ValidationResult(false, "loket(com.example.antrean.data.Loket).\n"
                  + " Expected:\n" + _infoLoket + "\n"
                  + " Found:\n" + _existingLoket);
        }
        final HashMap<String, TableInfo.Column> _columnsCustomer = new HashMap<String, TableInfo.Column>(6);
        _columnsCustomer.put("id_customer", new TableInfo.Column("id_customer", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomer.put("nama_customer", new TableInfo.Column("nama_customer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomer.put("alamat_customer", new TableInfo.Column("alamat_customer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomer.put("phone_customer", new TableInfo.Column("phone_customer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomer.put("email_customer", new TableInfo.Column("email_customer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomer.put("password_customer", new TableInfo.Column("password_customer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCustomer = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCustomer = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCustomer = new TableInfo("customer", _columnsCustomer, _foreignKeysCustomer, _indicesCustomer);
        final TableInfo _existingCustomer = TableInfo.read(db, "customer");
        if (!_infoCustomer.equals(_existingCustomer)) {
          return new RoomOpenHelper.ValidationResult(false, "customer(com.example.antrean.data.Customer).\n"
                  + " Expected:\n" + _infoCustomer + "\n"
                  + " Found:\n" + _existingCustomer);
        }
        final HashMap<String, TableInfo.Column> _columnsPegawai = new HashMap<String, TableInfo.Column>(7);
        _columnsPegawai.put("id_pegawai", new TableInfo.Column("id_pegawai", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPegawai.put("nama_pegawai", new TableInfo.Column("nama_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPegawai.put("alamat_pegawai", new TableInfo.Column("alamat_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPegawai.put("phone_pegawai", new TableInfo.Column("phone_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPegawai.put("email_pegawai", new TableInfo.Column("email_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPegawai.put("password_pegawai", new TableInfo.Column("password_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPegawai.put("jabatan_pegawai", new TableInfo.Column("jabatan_pegawai", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPegawai = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPegawai = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPegawai = new TableInfo("pegawai", _columnsPegawai, _foreignKeysPegawai, _indicesPegawai);
        final TableInfo _existingPegawai = TableInfo.read(db, "pegawai");
        if (!_infoPegawai.equals(_existingPegawai)) {
          return new RoomOpenHelper.ValidationResult(false, "pegawai(com.example.antrean.data.Pegawai).\n"
                  + " Expected:\n" + _infoPegawai + "\n"
                  + " Found:\n" + _existingPegawai);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "dbbfc541490d123435cbdc7f54d64183", "60536db7757a80aca25c6825eed7d51e");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "antrean","booking","login_pegawai","login_customer","perusahaan","loket","customer","pegawai");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `antrean`");
      _db.execSQL("DELETE FROM `booking`");
      _db.execSQL("DELETE FROM `login_pegawai`");
      _db.execSQL("DELETE FROM `login_customer`");
      _db.execSQL("DELETE FROM `perusahaan`");
      _db.execSQL("DELETE FROM `loket`");
      _db.execSQL("DELETE FROM `customer`");
      _db.execSQL("DELETE FROM `pegawai`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(AntreanDao.class, AntreanDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BookingDao.class, BookingDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LoginDao.class, LoginDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LoginCustomerDao.class, LoginCustomerDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PerusahaanDao.class, PerusahaanDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LoketDao.class, LoketDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CustomerDao.class, CustomerDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PegawaiDao.class, PegawaiDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public AntreanDao antreanDao() {
    if (_antreanDao != null) {
      return _antreanDao;
    } else {
      synchronized(this) {
        if(_antreanDao == null) {
          _antreanDao = new AntreanDao_Impl(this);
        }
        return _antreanDao;
      }
    }
  }

  @Override
  public BookingDao bookingDao() {
    if (_bookingDao != null) {
      return _bookingDao;
    } else {
      synchronized(this) {
        if(_bookingDao == null) {
          _bookingDao = new BookingDao_Impl(this);
        }
        return _bookingDao;
      }
    }
  }

  @Override
  public LoginDao loginDao() {
    if (_loginDao != null) {
      return _loginDao;
    } else {
      synchronized(this) {
        if(_loginDao == null) {
          _loginDao = new LoginDao_Impl(this);
        }
        return _loginDao;
      }
    }
  }

  @Override
  public LoginCustomerDao loginCustomerDao() {
    if (_loginCustomerDao != null) {
      return _loginCustomerDao;
    } else {
      synchronized(this) {
        if(_loginCustomerDao == null) {
          _loginCustomerDao = new LoginCustomerDao_Impl(this);
        }
        return _loginCustomerDao;
      }
    }
  }

  @Override
  public PerusahaanDao perusahaanDao() {
    if (_perusahaanDao != null) {
      return _perusahaanDao;
    } else {
      synchronized(this) {
        if(_perusahaanDao == null) {
          _perusahaanDao = new PerusahaanDao_Impl(this);
        }
        return _perusahaanDao;
      }
    }
  }

  @Override
  public LoketDao loketDao() {
    if (_loketDao != null) {
      return _loketDao;
    } else {
      synchronized(this) {
        if(_loketDao == null) {
          _loketDao = new LoketDao_Impl(this);
        }
        return _loketDao;
      }
    }
  }

  @Override
  public CustomerDao customerDao() {
    if (_customerDao != null) {
      return _customerDao;
    } else {
      synchronized(this) {
        if(_customerDao == null) {
          _customerDao = new CustomerDao_Impl(this);
        }
        return _customerDao;
      }
    }
  }

  @Override
  public PegawaiDao pegawaiDao() {
    if (_pegawaiDao != null) {
      return _pegawaiDao;
    } else {
      synchronized(this) {
        if(_pegawaiDao == null) {
          _pegawaiDao = new PegawaiDao_Impl(this);
        }
        return _pegawaiDao;
      }
    }
  }
}
