package com.example.antrean.verification

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class RemoteOtpDelivery(
    private val endpoint: String,
    private val apiKey: String
) : OtpDelivery {

    override suspend fun deliver(email: String, code: String): Boolean = withContext(Dispatchers.IO) {
        val payload = JSONObject()
            .put("email", email)
            .put("code", code)
            .toString()

        var connection: HttpURLConnection? = null
        try {
            connection = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = CONNECT_TIMEOUT_MS
                readTimeout = READ_TIMEOUT_MS
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
                setRequestProperty("Accept", "application/json")
                if (apiKey.isNotBlank()) {
                    setRequestProperty("Authorization", "Bearer $apiKey")
                }
            }
            connection.outputStream.use { it.write(payload.toByteArray(Charsets.UTF_8)) }

            val status = connection.responseCode
            if (status !in HTTP_SUCCESS) {
                Log.w(TAG, "OTP endpoint returned HTTP $status")
            }
            status in HTTP_SUCCESS
        } catch (exception: Exception) {
            Log.w(TAG, "Failed to send OTP email", exception)
            false
        } finally {
            connection?.disconnect()
        }
    }

    private companion object {
        const val TAG = "RemoteOtpDelivery"
        const val CONNECT_TIMEOUT_MS = 15_000
        const val READ_TIMEOUT_MS = 15_000
        val HTTP_SUCCESS = 200..299
    }
}
