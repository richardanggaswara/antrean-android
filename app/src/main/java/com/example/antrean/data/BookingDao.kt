package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {
    @Query("SELECT * FROM booking ORDER BY id_booking DESC")
    fun getAll(): Flow<List<Booking>>

    @Insert
    suspend fun insert(item: Booking): Long

    @Update
    suspend fun update(item: Booking)

    @Delete
    suspend fun delete(item: Booking)
}
