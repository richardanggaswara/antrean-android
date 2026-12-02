package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "loket")
data class Loket(
    @PrimaryKey
    val id_loket: String,
    val nomor_loket: String,
    val id_pegawai: String,
    val open_status: Int
)
