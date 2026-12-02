package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LoginDao {
    @Query("SELECT * FROM login_pegawai ORDER BY id_login DESC")
    fun getAll(): Flow<List<Login>>

    @Insert
    suspend fun insert(item: Login): Long

    @Update
    suspend fun update(item: Login)

    @Delete
    suspend fun delete(item: Login)

    @Query("SELECT login_pegawai.* FROM login_pegawai INNER JOIN pegawai ON login_pegawai.id_pegawai = pegawai.id_pegawai WHERE login_pegawai.id_pegawai = :idPegawai AND pegawai.password_pegawai = :password LIMIT 1")
    suspend fun login(idPegawai: String, password: String): Login?
}
