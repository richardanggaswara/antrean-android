package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "antrean")
data class Antrean(
    @PrimaryKey(autoGenerate = true)
    val id_antrean: Long = 0,
    val nomor_antrean: String,
    val id_perusahaan: String,
    val id_booking: String,
    val sisa_antrean: Int,
    val id_loket: String,
    val qr_code: String,
    val estimasi_waktu: String,
    val tanggal_waktu: String,
    val batalkan: Int = 0 // 0 = aktif, 1 = dibatalkan
)
