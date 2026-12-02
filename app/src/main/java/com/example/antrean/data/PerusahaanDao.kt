package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PerusahaanDao {
    @Query("SELECT * FROM perusahaan ORDER BY id_perusahaan DESC")
    fun getAll(): Flow<List<Perusahaan>>

    @Insert
    suspend fun insert(item: Perusahaan)

    @Update
    suspend fun update(item: Perusahaan)

    @Delete
    suspend fun delete(item: Perusahaan)
}
