package com.example.antrean.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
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
public final class LoketDao_Impl implements LoketDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Loket> __insertionAdapterOfLoket;

  private final EntityDeletionOrUpdateAdapter<Loket> __deletionAdapterOfLoket;

  private final EntityDeletionOrUpdateAdapter<Loket> __updateAdapterOfLoket;

  public LoketDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLoket = new EntityInsertionAdapter<Loket>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `loket` (`id_loket`,`nomor_loket`,`id_pegawai`,`open_status`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Loket entity) {
        statement.bindString(1, entity.getId_loket());
        statement.bindString(2, entity.getNomor_loket());
        statement.bindString(3, entity.getId_pegawai());
        statement.bindLong(4, entity.getOpen_status());
      }
    };
    this.__deletionAdapterOfLoket = new EntityDeletionOrUpdateAdapter<Loket>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `loket` WHERE `id_loket` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Loket entity) {
        statement.bindString(1, entity.getId_loket());
      }
    };
    this.__updateAdapterOfLoket = new EntityDeletionOrUpdateAdapter<Loket>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `loket` SET `id_loket` = ?,`nomor_loket` = ?,`id_pegawai` = ?,`open_status` = ? WHERE `id_loket` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Loket entity) {
        statement.bindString(1, entity.getId_loket());
        statement.bindString(2, entity.getNomor_loket());
        statement.bindString(3, entity.getId_pegawai());
        statement.bindLong(4, entity.getOpen_status());
        statement.bindString(5, entity.getId_loket());
      }
    };
  }

  @Override
  public Object insert(final Loket item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLoket.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Loket item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfLoket.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Loket item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfLoket.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Loket>> getAll() {
    final String _sql = "SELECT * FROM loket ORDER BY id_loket DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"loket"}, new Callable<List<Loket>>() {
      @Override
      @NonNull
      public List<Loket> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdLoket = CursorUtil.getColumnIndexOrThrow(_cursor, "id_loket");
          final int _cursorIndexOfNomorLoket = CursorUtil.getColumnIndexOrThrow(_cursor, "nomor_loket");
          final int _cursorIndexOfIdPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "id_pegawai");
          final int _cursorIndexOfOpenStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "open_status");
          final List<Loket> _result = new ArrayList<Loket>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Loket _item;
            final String _tmpId_loket;
            _tmpId_loket = _cursor.getString(_cursorIndexOfIdLoket);
            final String _tmpNomor_loket;
            _tmpNomor_loket = _cursor.getString(_cursorIndexOfNomorLoket);
            final String _tmpId_pegawai;
            _tmpId_pegawai = _cursor.getString(_cursorIndexOfIdPegawai);
            final int _tmpOpen_status;
            _tmpOpen_status = _cursor.getInt(_cursorIndexOfOpenStatus);
            _item = new Loket(_tmpId_loket,_tmpNomor_loket,_tmpId_pegawai,_tmpOpen_status);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
