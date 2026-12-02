package com.example.antrean.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "login_pegawai")
data class Login(
    @PrimaryKey(autoGenerate = true)
    val id_login: Long = 0,
    val id_pegawai: String,
    val id_perusahaan: String
)
