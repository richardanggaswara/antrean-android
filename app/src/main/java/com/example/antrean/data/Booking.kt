package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "booking")
data class Booking(
    @PrimaryKey(autoGenerate = true)
    val id_booking: Long = 0,
    val check_in: String,
    val check_out: String,
    val price: Double,
    val id_customer: String,
    val subject_note: String,
    val service: String,
    val id_perusahaan: String
)
