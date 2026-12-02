package com.example.antrean.verification

import android.content.Context
import com.example.antrean.BuildConfig

object OtpDeliveryFactory {
    fun create(context: Context): OtpDelivery {
        val endpoint = BuildConfig.OTP_API_URL
        return if (endpoint.isNotBlank()) {
            RemoteOtpDelivery(endpoint, BuildConfig.OTP_API_KEY)
        } else {
            DemoOtpDelivery(context)
        }
    }
}
