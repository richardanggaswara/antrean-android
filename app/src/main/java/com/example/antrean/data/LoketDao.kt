package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LoketDao {
    @Query("SELECT * FROM loket ORDER BY id_loket DESC")
    fun getAll(): Flow<List<Loket>>

    @Insert
    suspend fun insert(item: Loket)

    @Update
    suspend fun update(item: Loket)

    @Delete
    suspend fun delete(item: Loket)
}
