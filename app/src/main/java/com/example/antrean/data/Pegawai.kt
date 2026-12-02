package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pegawai")
data class Pegawai(
    @PrimaryKey
    val id_pegawai: String,
    val nama_pegawai: String,
    val alamat_pegawai: String,
    val phone_pegawai: String,
    val email_pegawai: String,
    val password_pegawai: String,
    val jabatan_pegawai: String
)
