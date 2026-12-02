package com.example.antrean.verification

interface OtpDelivery {
    suspend fun deliver(email: String, code: String): Boolean
}
