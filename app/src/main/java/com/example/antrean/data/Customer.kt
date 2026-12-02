package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customer")
data class Customer(
    @PrimaryKey
    val id_customer: String,
    val nama_customer: String,
    val alamat_customer: String,
    val phone_customer: String,
    val email_customer: String,
    val password_customer: String
)
