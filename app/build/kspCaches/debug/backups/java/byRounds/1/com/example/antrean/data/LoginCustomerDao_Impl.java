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
public final class LoginCustomerDao_Impl implements LoginCustomerDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LoginCustomer> __insertionAdapterOfLoginCustomer;

  private final EntityDeletionOrUpdateAdapter<LoginCustomer> __deletionAdapterOfLoginCustomer;

  private final EntityDeletionOrUpdateAdapter<LoginCustomer> __updateAdapterOfLoginCustomer;

  public LoginCustomerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLoginCustomer = new EntityInsertionAdapter<LoginCustomer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `login_customer` (`id_login_customer`,`id_customer`,`id_perusahaan`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LoginCustomer entity) {
        statement.bindLong(1, entity.getId_login_customer());
        statement.bindString(2, entity.getId_customer());
        statement.bindString(3, entity.getId_perusahaan());
      }
    };
    this.__deletionAdapterOfLoginCustomer = new EntityDeletionOrUpdateAdapter<LoginCustomer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `login_customer` WHERE `id_login_customer` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LoginCustomer entity) {
        statement.bindLong(1, entity.getId_login_customer());
      }
    };
    this.__updateAdapterOfLoginCustomer = new EntityDeletionOrUpdateAdapter<LoginCustomer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `login_customer` SET `id_login_customer` = ?,`id_customer` = ?,`id_perusahaan` = ? WHERE `id_login_customer` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LoginCustomer entity) {
        statement.bindLong(1, entity.getId_login_customer());
        statement.bindString(2, entity.getId_customer());
        statement.bindString(3, entity.getId_perusahaan());
        statement.bindLong(4, entity.getId_login_customer());
      }
    };
  }

  @Override
  public Object insert(final LoginCustomer item, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfLoginCustomer.insertAndReturnId(item);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final LoginCustomer item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfLoginCustomer.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final LoginCustomer item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfLoginCustomer.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<LoginCustomer>> getAll() {
    final String _sql = "SELECT * FROM login_customer ORDER BY id_login_customer DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"login_customer"}, new Callable<List<LoginCustomer>>() {
      @Override
      @NonNull
      public List<LoginCustomer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdLoginCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "id_login_customer");
          final int _cursorIndexOfIdCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "id_customer");
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final List<LoginCustomer> _result = new ArrayList<LoginCustomer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LoginCustomer _item;
            final long _tmpId_login_customer;
            _tmpId_login_customer = _cursor.getLong(_cursorIndexOfIdLoginCustomer);
            final String _tmpId_customer;
            _tmpId_customer = _cursor.getString(_cursorIndexOfIdCustomer);
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            _item = new LoginCustomer(_tmpId_login_customer,_tmpId_customer,_tmpId_perusahaan);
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
  public Object login(final String idCustomer, final String password,
      final Continuation<? super LoginCustomer> $completion) {
    final String _sql = "SELECT login_customer.* FROM login_customer INNER JOIN customer ON login_customer.id_customer = customer.id_customer WHERE login_customer.id_customer = ? AND customer.password_customer = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, idCustomer);
    _argIndex = 2;
    _statement.bindString(_argIndex, password);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<LoginCustomer>() {
      @Override
      @Nullable
      public LoginCustomer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdLoginCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "id_login_customer");
          final int _cursorIndexOfIdCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "id_customer");
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final LoginCustomer _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId_login_customer;
            _tmpId_login_customer = _cursor.getLong(_cursorIndexOfIdLoginCustomer);
            final String _tmpId_customer;
            _tmpId_customer = _cursor.getString(_cursorIndexOfIdCustomer);
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            _result = new LoginCustomer(_tmpId_login_customer,_tmpId_customer,_tmpId_perusahaan);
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
