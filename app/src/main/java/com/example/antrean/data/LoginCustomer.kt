package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "login_customer")
data class LoginCustomer(
    @PrimaryKey(autoGenerate = true)
    val id_login_customer: Long = 0,
    val id_customer: String,
    val id_perusahaan: String
)
