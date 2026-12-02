package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "perusahaan")
data class Perusahaan(
    @PrimaryKey
    val id_perusahaan: String,
    val nama_perusahaan: String,
    val tipe_perusahaan: String,
    val telp_perusahaan: String,
    val email_perusahaan: String,
    val service_perusahaan: String
)
