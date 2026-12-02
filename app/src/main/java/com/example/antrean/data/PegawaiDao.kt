package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PegawaiDao {
    @Query("SELECT * FROM pegawai ORDER BY id_pegawai DESC")
    fun getAll(): Flow<List<Pegawai>>

    @Insert
    suspend fun insert(item: Pegawai)

    @Update
    suspend fun update(item: Pegawai)

    @Delete
    suspend fun delete(item: Pegawai)
}
