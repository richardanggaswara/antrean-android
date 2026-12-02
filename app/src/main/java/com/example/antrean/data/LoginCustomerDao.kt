package com.example.antrean.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LoginCustomerDao {
    @Query("SELECT * FROM login_customer ORDER BY id_login_customer DESC")
    fun getAll(): Flow<List<LoginCustomer>>

    @Query("SELECT login_customer.* FROM login_customer INNER JOIN customer ON login_customer.id_customer = customer.id_customer WHERE login_customer.id_customer = :idCustomer AND customer.password_customer = :password LIMIT 1")
    suspend fun login(idCustomer: String, password: String): LoginCustomer?

    @Insert
    suspend fun insert(item: LoginCustomer): Long

    @Update
    suspend fun update(item: LoginCustomer)

    @Delete
    suspend fun delete(item: LoginCustomer)
}
