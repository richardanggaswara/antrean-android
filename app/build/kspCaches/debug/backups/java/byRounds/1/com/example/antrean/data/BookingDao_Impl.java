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
public final class BookingDao_Impl implements BookingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Booking> __insertionAdapterOfBooking;

  private final EntityDeletionOrUpdateAdapter<Booking> __deletionAdapterOfBooking;

  private final EntityDeletionOrUpdateAdapter<Booking> __updateAdapterOfBooking;

  public BookingDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBooking = new EntityInsertionAdapter<Booking>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `booking` (`id_booking`,`check_in`,`check_out`,`price`,`id_customer`,`subject_note`,`service`,`id_perusahaan`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Booking entity) {
        statement.bindLong(1, entity.getId_booking());
        statement.bindString(2, entity.getCheck_in());
        statement.bindString(3, entity.getCheck_out());
        statement.bindDouble(4, entity.getPrice());
        statement.bindString(5, entity.getId_customer());
        statement.bindString(6, entity.getSubject_note());
        statement.bindString(7, entity.getService());
        statement.bindString(8, entity.getId_perusahaan());
      }
    };
    this.__deletionAdapterOfBooking = new EntityDeletionOrUpdateAdapter<Booking>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `booking` WHERE `id_booking` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Booking entity) {
        statement.bindLong(1, entity.getId_booking());
      }
    };
    this.__updateAdapterOfBooking = new EntityDeletionOrUpdateAdapter<Booking>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `booking` SET `id_booking` = ?,`check_in` = ?,`check_out` = ?,`price` = ?,`id_customer` = ?,`subject_note` = ?,`service` = ?,`id_perusahaan` = ? WHERE `id_booking` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Booking entity) {
        statement.bindLong(1, entity.getId_booking());
        statement.bindString(2, entity.getCheck_in());
        statement.bindString(3, entity.getCheck_out());
        statement.bindDouble(4, entity.getPrice());
        statement.bindString(5, entity.getId_customer());
        statement.bindString(6, entity.getSubject_note());
        statement.bindString(7, entity.getService());
        statement.bindString(8, entity.getId_perusahaan());
        statement.bindLong(9, entity.getId_booking());
      }
    };
  }

  @Override
  public Object insert(final Booking item, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfBooking.insertAndReturnId(item);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Booking item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfBooking.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Booking item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfBooking.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Booking>> getAll() {
    final String _sql = "SELECT * FROM booking ORDER BY id_booking DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"booking"}, new Callable<List<Booking>>() {
      @Override
      @NonNull
      public List<Booking> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdBooking = CursorUtil.getColumnIndexOrThrow(_cursor, "id_booking");
          final int _cursorIndexOfCheckIn = CursorUtil.getColumnIndexOrThrow(_cursor, "check_in");
          final int _cursorIndexOfCheckOut = CursorUtil.getColumnIndexOrThrow(_cursor, "check_out");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfIdCustomer = CursorUtil.getColumnIndexOrThrow(_cursor, "id_customer");
          final int _cursorIndexOfSubjectNote = CursorUtil.getColumnIndexOrThrow(_cursor, "subject_note");
          final int _cursorIndexOfService = CursorUtil.getColumnIndexOrThrow(_cursor, "service");
          final int _cursorIndexOfIdPerusahaan = CursorUtil.getColumnIndexOrThrow(_cursor, "id_perusahaan");
          final List<Booking> _result = new ArrayList<Booking>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Booking _item;
            final long _tmpId_booking;
            _tmpId_booking = _cursor.getLong(_cursorIndexOfIdBooking);
            final String _tmpCheck_in;
            _tmpCheck_in = _cursor.getString(_cursorIndexOfCheckIn);
            final String _tmpCheck_out;
            _tmpCheck_out = _cursor.getString(_cursorIndexOfCheckOut);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final String _tmpId_customer;
            _tmpId_customer = _cursor.getString(_cursorIndexOfIdCustomer);
            final String _tmpSubject_note;
            _tmpSubject_note = _cursor.getString(_cursorIndexOfSubjectNote);
            final String _tmpService;
            _tmpService = _cursor.getString(_cursorIndexOfService);
            final String _tmpId_perusahaan;
            _tmpId_perusahaan = _cursor.getString(_cursorIndexOfIdPerusahaan);
            _item = new Booking(_tmpId_booking,_tmpCheck_in,_tmpCheck_out,_tmpPrice,_tmpId_customer,_tmpSubject_note,_tmpService,_tmpId_perusahaan);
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
