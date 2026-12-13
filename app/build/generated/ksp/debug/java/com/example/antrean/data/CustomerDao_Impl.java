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
public final class CustomerDao_Impl implements CustomerDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Customer> __insertionAdapterOfCustomer;

  private final EntityDeletionOrUpdateAdapter<Customer> __deletionAdapterOfCustomer;

  private final EntityDeletionOrUpdateAdapter<Customer> __updateAdapterOfCustomer;

  public CustomerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCustomer = new EntityInsertionAdapter<Customer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `customer` (`id_customer`,`nama_customer`,`alamat_customer`,`phone_customer`,`email_customer`,`password_customer`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Customer entity) {
        statement.bindString(1, entity.getId_customer());
        statement.bindString(2, entity.getNama_customer());
        statement.bindString(3, entity.getAlamat_customer());
        statement.bindString(4, entity.getPhone_customer());
        statement.bindString(5, entity.getEmail_customer());
        statement.bindString(6, entity.getPassword_customer());
      }
    };
    this.__deletionAdapterOfCustomer = new EntityDeletionOrUpdateAdapter<Customer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `customer` WHERE `id_customer` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Customer entity) {
        statement.bindString(1, entity.getId_customer());
      }
    };
    this.__updateAdapterOfCustomer = new EntityDeletionOrUpdateAdapter<Customer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `customer` SET `id_customer` = ?,`nama_customer` = ?,`alamat_customer` = ?,`phone_customer` = ?,`email_customer` = ?,`password_customer` = ? WHERE `id_customer` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Customer entity) {
        statement.bindString(1, entity.getId_customer());
        statement.bindString(2, entity.getNama_customer());
        statement.bindString(3, entity.getAlamat_customer());
        statement.bindString(4, entity.getPhone_customer());
        statement.bindString(5, entity.getEmail_customer());
        statement.bindString(6, entity.getPassword_customer());
        statement.bindString(7, entity.getId_customer());
      }
    };
  }

  @Override
  public Object insert(final Customer item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCustomer.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Customer item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCustomer.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Customer item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCustomer.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Customer>> getAll() {
    final String _sql = "SELECT * FROM customer ORDER BY id_customer DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"customer"}, new Callable<List<Customer>>() {
      @Override
      @NonNull
      public List<Customer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "id_customer");
          final int _cursorIndexOfNamaCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_customer");
          final int _cursorIndexOfAlamatCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "alamat_customer");
          final int _cursorIndexOfPhoneCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "phone_customer");
          final int _cursorIndexOfEmailCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "email_customer");
          final int _cursorIndexOfPasswordCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "password_customer");
          final List<Customer> _result = new ArrayList<Customer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Customer _item;
            final String _tmpId_customer;
            _tmpId_customer = _cursor.getString(_cursorIndexOfIdCustomer);
            final String _tmpNama_customer;
            _tmpNama_customer = _cursor.getString(_cursorIndexOfNamaCustomer);
            final String _tmpAlamat_customer;
            _tmpAlamat_customer = _cursor.getString(_cursorIndexOfAlamatCustomer);
            final String _tmpPhone_customer;
            _tmpPhone_customer = _cursor.getString(_cursorIndexOfPhoneCustomer);
            final String _tmpEmail_customer;
            _tmpEmail_customer = _cursor.getString(_cursorIndexOfEmailCustomer);
            final String _tmpPassword_customer;
            _tmpPassword_customer = _cursor.getString(_cursorIndexOfPasswordCustomer);
            _item = new Customer(_tmpId_customer,_tmpNama_customer,_tmpAlamat_customer,_tmpPhone_customer,_tmpEmail_customer,_tmpPassword_customer);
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
  public Object getById(final String idCustomer, final Continuation<? super Customer> $completion) {
    final String _sql = "SELECT * FROM customer WHERE id_customer = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, idCustomer);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Customer>() {
      @Override
      @Nullable
      public Customer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "id_customer");
          final int _cursorIndexOfNamaCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_customer");
          final int _cursorIndexOfAlamatCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "alamat_customer");
          final int _cursorIndexOfPhoneCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "phone_customer");
          final int _cursorIndexOfEmailCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "email_customer");
          final int _cursorIndexOfPasswordCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "password_customer");
          final Customer _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId_customer;
            _tmpId_customer = _cursor.getString(_cursorIndexOfIdCustomer);
            final String _tmpNama_customer;
            _tmpNama_customer = _cursor.getString(_cursorIndexOfNamaCustomer);
            final String _tmpAlamat_customer;
            _tmpAlamat_customer = _cursor.getString(_cursorIndexOfAlamatCustomer);
            final String _tmpPhone_customer;
            _tmpPhone_customer = _cursor.getString(_cursorIndexOfPhoneCustomer);
            final String _tmpEmail_customer;
            _tmpEmail_customer = _cursor.getString(_cursorIndexOfEmailCustomer);
            final String _tmpPassword_customer;
            _tmpPassword_customer = _cursor.getString(_cursorIndexOfPasswordCustomer);
            _result = new Customer(_tmpId_customer,_tmpNama_customer,_tmpAlamat_customer,_tmpPhone_customer,_tmpEmail_customer,_tmpPassword_customer);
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
