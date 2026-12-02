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
public final class PegawaiDao_Impl implements PegawaiDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Pegawai> __insertionAdapterOfPegawai;

  private final EntityDeletionOrUpdateAdapter<Pegawai> __deletionAdapterOfPegawai;

  private final EntityDeletionOrUpdateAdapter<Pegawai> __updateAdapterOfPegawai;

  public PegawaiDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPegawai = new EntityInsertionAdapter<Pegawai>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `pegawai` (`id_pegawai`,`nama_pegawai`,`alamat_pegawai`,`phone_pegawai`,`email_pegawai`,`password_pegawai`,`jabatan_pegawai`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Pegawai entity) {
        statement.bindString(1, entity.getId_pegawai());
        statement.bindString(2, entity.getNama_pegawai());
        statement.bindString(3, entity.getAlamat_pegawai());
        statement.bindString(4, entity.getPhone_pegawai());
        statement.bindString(5, entity.getEmail_pegawai());
        statement.bindString(6, entity.getPassword_pegawai());
        statement.bindString(7, entity.getJabatan_pegawai());
      }
    };
    this.__deletionAdapterOfPegawai = new EntityDeletionOrUpdateAdapter<Pegawai>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `pegawai` WHERE `id_pegawai` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Pegawai entity) {
        statement.bindString(1, entity.getId_pegawai());
      }
    };
    this.__updateAdapterOfPegawai = new EntityDeletionOrUpdateAdapter<Pegawai>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `pegawai` SET `id_pegawai` = ?,`nama_pegawai` = ?,`alamat_pegawai` = ?,`phone_pegawai` = ?,`email_pegawai` = ?,`password_pegawai` = ?,`jabatan_pegawai` = ? WHERE `id_pegawai` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Pegawai entity) {
        statement.bindString(1, entity.getId_pegawai());
        statement.bindString(2, entity.getNama_pegawai());
        statement.bindString(3, entity.getAlamat_pegawai());
        statement.bindString(4, entity.getPhone_pegawai());
        statement.bindString(5, entity.getEmail_pegawai());
        statement.bindString(6, entity.getPassword_pegawai());
        statement.bindString(7, entity.getJabatan_pegawai());
        statement.bindString(8, entity.getId_pegawai());
      }
    };
  }

  @Override
  public Object insert(final Pegawai item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPegawai.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Pegawai item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPegawai.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Pegawai item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPegawai.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Pegawai>> getAll() {
    final String _sql = "SELECT * FROM pegawai ORDER BY id_pegawai DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pegawai"}, new Callable<List<Pegawai>>() {
      @Override
      @NonNull
      public List<Pegawai> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "id_pegawai");
          final int _cursorIndexOfNamaPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_pegawai");
          final int _cursorIndexOfAlamatPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "alamat_pegawai");
          final int _cursorIndexOfPhonePegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "phone_pegawai");
          final int _cursorIndexOfEmailPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "email_pegawai");
          final int _cursorIndexOfPasswordPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "password_pegawai");
          final int _cursorIndexOfJabatanPegawai = CursorUtil.getColumnIndexOrThrow(_cursor, "jabatan_pegawai");
          final List<Pegawai> _result = new ArrayList<Pegawai>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Pegawai _item;
            final String _tmpId_pegawai;
            _tmpId_pegawai = _cursor.getString(_cursorIndexOfIdPegawai);
            final String _tmpNama_pegawai;
            _tmpNama_pegawai = _cursor.getString(_cursorIndexOfNamaPegawai);
            final String _tmpAlamat_pegawai;
            _tmpAlamat_pegawai = _cursor.getString(_cursorIndexOfAlamatPegawai);
            final String _tmpPhone_pegawai;
            _tmpPhone_pegawai = _cursor.getString(_cursorIndexOfPhonePegawai);
            final String _tmpEmail_pegawai;
            _tmpEmail_pegawai = _cursor.getString(_cursorIndexOfEmailPegawai);
            final String _tmpPassword_pegawai;
            _tmpPassword_pegawai = _cursor.getString(_cursorIndexOfPasswordPegawai);
            final String _tmpJabatan_pegawai;
            _tmpJabatan_pegawai = _cursor.getString(_cursorIndexOfJabatanPegawai);
            _item = new Pegawai(_tmpId_pegawai,_tmpNama_pegawai,_tmpAlamat_pegawai,_tmpPhone_pegawai,_tmpEmail_pegawai,_tmpPassword_pegawai,_tmpJabatan_pegawai);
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
