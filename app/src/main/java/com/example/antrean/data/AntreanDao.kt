package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AntreanDao {
    @Query("SELECT * FROM antrean ORDER BY id_antrean DESC")
    fun getAll(): Flow<List<Antrean>>

    @Insert
    suspend fun insert(item: Antrean): Long

    @Update
    suspend fun update(item: Antrean)

    @Delete
    suspend fun delete(item: Antrean)

    @Query("UPDATE antrean SET batalkan = 1 WHERE id_antrean = :id")
    suspend fun cancelById(id: Long)
}
