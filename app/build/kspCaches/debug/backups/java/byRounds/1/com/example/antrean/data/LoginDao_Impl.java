package com.example.antrean.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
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
public final class LoginDao_Impl implements LoginDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Login> __insertionAdapterOfLogin;

  private final EntityDeletionOrUpdateAdapter<Login> __deletionAdapterOfLogin;

  private final EntityDeletionOrUpdateAdapter<Login> __updateAdapterOfLogin;

  public LoginDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLogin = new EntityInsertionAdapter<Login>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `login_pegawai` (`id_login`,`id_pegawai`,`id_perusahaan`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Login entity) {
        statement.bindLong(1, entity.getId_login());
        statement.bindString(2, entity.getId_pegawai());
        statement.bindString(3, entity.getId_perusahaan());
      }
    };
    this.__deletionAdapterOfLogin = new EntityDeletionOrUpdateAdapter<Login>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `login_pegawai` WHERE `id_login` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Login entity) {
        statement.bindLong(1, entity.getId_login());
      }
    };
    this.__updateAdapterOfLogin = new EntityDeletionOrUpdateAdapter<Login>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `login_pegawai` SET `id_login` = ?,`id_pegawai` = ?,`id_perusahaan` = ? WHERE `id_login` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Login entity) {
        statement.bindLong(1, entity.getId_login());
        statement.bindString(2, entity.getId_pegawai());
        statement.bindString(3, entity.getId_perusahaan());
        statement.bindLong(4, entity.getId_login());
      }
    };
  }

  @Override
  public Object insert(final Login item, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfLogin.insertAndReturnId(item);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Login item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfLogin.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Login item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfLogin.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Login>> getAll() {
    final String _sql = "SELECT * FROM login_pegawai ORDER BY id_login DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"login_pegawai"}, new Callable<List<Login>>() {
      @Override
      @NonNull
      public List<Login> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdLogin = CursorUtil.getColumnIndexOrThrow(_cursor, "id_login");
          final int _cursorIndexOfIdPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "id_pegawai");
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final List<Login> _result = new ArrayList<Login>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Login _item;
            final long _tmpId_login;
            _tmpId_login = _cursor.getLong(_cursorIndexOfIdLogin);
            final String _tmpId_pegawai;
            _tmpId_pegawai = _cursor.getString(_cursorIndexOfIdPegawai);
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            _item = new Login(_tmpId_login,_tmpId_pegawai,_tmpId_perusahaan);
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
  public Object login(final String idPegawai, final String password,
      final Continuation<? super Login> $completion) {
    final String _sql = "SELECT login_pegawai.* FROM login_pegawai INNER JOIN pegawai ON login_pegawai.id_pegawai = pegawai.id_pegawai WHERE login_pegawai.id_pegawai = ? AND pegawai.password_pegawai = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, idPegawai);
    _argIndex = 2;
    _statement.bindString(_argIndex, password);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Login>() {
      @Override
      @Nullable
      public Login call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdLogin = CursorUtil.getColumnIndexOrThrow(_cursor, "id_login");
          final int _cursorIndexOfIdPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "id_pegawai");
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final Login _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId_login;
            _tmpId_login = _cursor.getLong(_cursorIndexOfIdLogin);
            final String _tmpId_pegawai;
            _tmpId_pegawai = _cursor.getString(_cursorIndexOfIdPegawai);
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            _result = new Login(_tmpId_login,_tmpId_pegawai,_tmpId_perusahaan);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
