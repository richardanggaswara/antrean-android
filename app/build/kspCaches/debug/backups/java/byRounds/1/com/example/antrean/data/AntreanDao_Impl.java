package com.example.antrean.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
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
public final class AntreanDao_Impl implements AntreanDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Antrean> __insertionAdapterOfAntrean;

  private final EntityDeletionOrUpdateAdapter<Antrean> __deletionAdapterOfAntrean;

  private final EntityDeletionOrUpdateAdapter<Antrean> __updateAdapterOfAntrean;

  private final SharedSQLiteStatement __preparedStmtOfCancelById;

  public AntreanDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAntrean = new EntityInsertionAdapter<Antrean>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `antrean` (`id_antrean`,`nomor_antrean`,`id_perusahaan`,`id_booking`,`sisa_antrean`,`id_loket`,`qr_code`,`estimasi_waktu`,`tanggal_waktu`,`batalkan`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Antrean entity) {
        statement.bindLong(1, entity.getId_antrean());
        statement.bindString(2, entity.getNomor_antrean());
        statement.bindString(3, entity.getId_perusahaan());
        statement.bindString(4, entity.getId_booking());
        statement.bindLong(5, entity.getSisa_antrean());
        statement.bindString(6, entity.getId_loket());
        statement.bindString(7, entity.getQr_code());
        statement.bindString(8, entity.getEstimasi_waktu());
        statement.bindString(9, entity.getTanggal_waktu());
        statement.bindLong(10, entity.getBatalkan());
      }
    };
    this.__deletionAdapterOfAntrean = new EntityDeletionOrUpdateAdapter<Antrean>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `antrean` WHERE `id_antrean` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Antrean entity) {
        statement.bindLong(1, entity.getId_antrean());
      }
    };
    this.__updateAdapterOfAntrean = new EntityDeletionOrUpdateAdapter<Antrean>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `antrean` SET `id_antrean` = ?,`nomor_antrean` = ?,`id_perusahaan` = ?,`id_booking` = ?,`sisa_antrean` = ?,`id_loket` = ?,`qr_code` = ?,`estimasi_waktu` = ?,`tanggal_waktu` = ?,`batalkan` = ? WHERE `id_antrean` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Antrean entity) {
        statement.bindLong(1, entity.getId_antrean());
        statement.bindString(2, entity.getNomor_antrean());
        statement.bindString(3, entity.getId_perusahaan());
        statement.bindString(4, entity.getId_booking());
        statement.bindLong(5, entity.getSisa_antrean());
        statement.bindString(6, entity.getId_loket());
        statement.bindString(7, entity.getQr_code());
        statement.bindString(8, entity.getEstimasi_waktu());
        statement.bindString(9, entity.getTanggal_waktu());
        statement.bindLong(10, entity.getBatalkan());
        statement.bindLong(11, entity.getId_antrean());
      }
    };
    this.__preparedStmtOfCancelById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE antrean SET batalkan = 1 WHERE id_antrean = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final Antrean item, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfAntrean.insertAndReturnId(item);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Antrean item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfAntrean.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Antrean item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfAntrean.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object cancelById(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfCancelById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfCancelById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Antrean>> getAll() {
    final String _sql = "SELECT * FROM antrean ORDER BY id_antrean DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"antrean"}, new Callable<List<Antrean>>() {
      @Override
      @NonNull
      public List<Antrean> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdAntrean = CursorUtil.getColumnIndexOrThrow(_cursor, "id_antrean");
          final int _cursorIndexOfNomorAntrean = CursorUtil.getColumnIndexOrThrow(_cursor, "nomor_antrean");
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final int _cursorIndexOfIdBooking = CursorUtil.getColumnIndexOrThrow(_cursor, "id_booking");
          final int _cursorIndexOfSisaAntrean = CursorUtil.getColumnIndexOrThrow(_cursor, "sisa_antrean");
          final int _cursorIndexOfIdLoket = CursorUtil.getColumnIndexOrThrow(_cursor, "id_loket");
          final int _cursorIndexOfQrCode = CursorUtil.getColumnIndexOrThrow(_cursor, "qr_code");
          final int _cursorIndexOfEstimasiWaktu = CursorUtil.getColumnIndexOrThrow(_cursor, "estimasi_waktu");
          final int _cursorIndexOfTanggalWaktu = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_waktu");
          final int _cursorIndexOfBatalkan = CursorUtil.getColumnIndexOrThrow(_cursor, "batalkan");
          final List<Antrean> _result = new ArrayList<Antrean>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Antrean _item;
            final long _tmpId_antrean;
            _tmpId_antrean = _cursor.getLong(_cursorIndexOfIdAntrean);
            final String _tmpNomor_antrean;
            _tmpNomor_antrean = _cursor.getString(_cursorIndexOfNomorAntrean);
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            final String _tmpId_booking;
            _tmpId_booking = _cursor.getString(_cursorIndexOfIdBooking);
            final int _tmpSisa_antrean;
            _tmpSisa_antrean = _cursor.getInt(_cursorIndexOfSisaAntrean);
            final String _tmpId_loket;
            _tmpId_loket = _cursor.getString(_cursorIndexOfIdLoket);
            final String _tmpQr_code;
            _tmpQr_code = _cursor.getString(_cursorIndexOfQrCode);
            final String _tmpEstimasi_waktu;
            _tmpEstimasi_waktu = _cursor.getString(_cursorIndexOfEstimasiWaktu);
            final String _tmpTanggal_waktu;
            _tmpTanggal_waktu = _cursor.getString(_cursorIndexOfTanggalWaktu);
            final int _tmpBatalkan;
            _tmpBatalkan = _cursor.getInt(_cursorIndexOfBatalkan);
            _item = new Antrean(_tmpId_antrean,_tmpNomor_antrean,_tmpId_perusahaan,_tmpId_booking,_tmpSisa_antrean,_tmpId_loket,_tmpQr_code,_tmpEstimasi_waktu,_tmpTanggal_waktu,_tmpBatalkan);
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
