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
public final class PerusahaanDao_Impl implements PerusahaanDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Perusahaan> __insertionAdapterOfPerusahaan;

  private final EntityDeletionOrUpdateAdapter<Perusahaan> __deletionAdapterOfPerusahaan;

  private final EntityDeletionOrUpdateAdapter<Perusahaan> __updateAdapterOfPerusahaan;

  public PerusahaanDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPerusahaan = new EntityInsertionAdapter<Perusahaan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `perusahaan` (`id_perusahaan`,`nama_perusahaan`,`tipe_perusahaan`,`telp_perusahaan`,`email_perusahaan`,`service_perusahaan`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Perusahaan entity) {
        statement.bindString(1, entity.getId_perusahaan());
        statement.bindString(2, entity.getNama_perusahaan());
        statement.bindString(3, entity.getTipe_perusahaan());
        statement.bindString(4, entity.getTelp_perusahaan());
        statement.bindString(5, entity.getEmail_perusahaan());
        statement.bindString(6, entity.getService_perusahaan());
      }
    };
    this.__deletionAdapterOfPerusahaan = new EntityDeletionOrUpdateAdapter<Perusahaan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `perusahaan` WHERE `id_perusahaan` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Perusahaan entity) {
        statement.bindString(1, entity.getId_perusahaan());
      }
    };
    this.__updateAdapterOfPerusahaan = new EntityDeletionOrUpdateAdapter<Perusahaan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `perusahaan` SET `id_perusahaan` = ?,`nama_perusahaan` = ?,`tipe_perusahaan` = ?,`telp_perusahaan` = ?,`email_perusahaan` = ?,`service_perusahaan` = ? WHERE `id_perusahaan` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Perusahaan entity) {
        statement.bindString(1, entity.getId_perusahaan());
        statement.bindString(2, entity.getNama_perusahaan());
        statement.bindString(3, entity.getTipe_perusahaan());
        statement.bindString(4, entity.getTelp_perusahaan());
        statement.bindString(5, entity.getEmail_perusahaan());
        statement.bindString(6, entity.getService_perusahaan());
        statement.bindString(7, entity.getId_perusahaan());
      }
    };
  }

  @Override
  public Object insert(final Perusahaan item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPerusahaan.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Perusahaan item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPerusahaan.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Perusahaan item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPerusahaan.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Perusahaan>> getAll() {
    final String _sql = "SELECT * FROM perusahaan ORDER BY id_perusahaan DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"perusahaan"}, new Callable<List<Perusahaan>>() {
      @Override
      @NonNull
      public List<Perusahaan> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final int _cursorIndexOfNamaPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_perusahaan");
          final int _cursorIndexOfTipePerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "tipe_perusahaan");
          final int _cursorIndexOfTelpPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "telp_perusahaan");
          final int _cursorIndexOfEmailPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "email_perusahaan");
          final int _cursorIndexOfServicePerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "service_perusahaan");
          final List<Perusahaan> _result = new ArrayList<Perusahaan>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Perusahaan _item;
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            final String _tmpNama_perusahaan;
            _tmpNama_perusahaan = _cursor.getString(_cursorIndexOfNamaPerusahaan);
            final String _tmpTipe_perusahaan;
            _tmpTipe_perusahaan = _cursor.getString(_cursorIndexOfTipePerusahaan);
            final String _tmpTelp_perusahaan;
            _tmpTelp_perusahaan = _cursor.getString(_cursorIndexOfTelpPerusahaan);
            final String _tmpEmail_perusahaan;
            _tmpEmail_perusahaan = _cursor.getString(_cursorIndexOfEmailPerusahaan);
            final String _tmpService_perusahaan;
            _tmpService_perusahaan = _cursor.getString(_cursorIndexOfServicePerusahaan);
            _item = new Perusahaan(_tmpId_perusahaan,_tmpNama_perusahaan,_tmpTipe_perusahaan,_tmpTelp_perusahaan,_tmpEmail_perusahaan,_tmpService_perusahaan);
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
  public Object getById(final String idPerusahaan,
      final Continuation<? super Perusahaan> $completion) {
    final String _sql = "SELECT * FROM perusahaan WHERE id_perusahaan = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, idPerusahaan);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Perusahaan>() {
      @Override
      @Nullable
      public Perusahaan call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final int _cursorIndexOfNamaPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_perusahaan");
          final int _cursorIndexOfTipePerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "tipe_perusahaan");
          final int _cursorIndexOfTelpPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "telp_perusahaan");
          final int _cursorIndexOfEmailPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "email_perusahaan");
          final int _cursorIndexOfServicePerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "service_perusahaan");
          final Perusahaan _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            final String _tmpNama_perusahaan;
            _tmpNama_perusahaan = _cursor.getString(_cursorIndexOfNamaPerusahaan);
            final String _tmpTipe_perusahaan;
            _tmpTipe_perusahaan = _cursor.getString(_cursorIndexOfTipePerusahaan);
            final String _tmpTelp_perusahaan;
            _tmpTelp_perusahaan = _cursor.getString(_cursorIndexOfTelpPerusahaan);
            final String _tmpEmail_perusahaan;
            _tmpEmail_perusahaan = _cursor.getString(_cursorIndexOfEmailPerusahaan);
            final String _tmpService_perusahaan;
            _tmpService_perusahaan = _cursor.getString(_cursorIndexOfServicePerusahaan);
            _result = new Perusahaan(_tmpId_perusahaan,_tmpNama_perusahaan,_tmpTipe_perusahaan,_tmpTelp_perusahaan,_tmpEmail_perusahaan,_tmpService_perusahaan);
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
