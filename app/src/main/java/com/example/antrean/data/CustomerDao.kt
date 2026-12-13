package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {
    @Query("SELECT * FROM customer ORDER BY id_customer DESC")
    fun getAll(): Flow<List<Customer>>

    @Query("SELECT * FROM customer WHERE id_customer = :idCustomer LIMIT 1")
    suspend fun getById(idCustomer: String): Customer?

    @Insert
    suspend fun insert(item: Customer)

    @Update
    suspend fun update(item: Customer)

    @Delete
    suspend fun delete(item: Customer)
}
