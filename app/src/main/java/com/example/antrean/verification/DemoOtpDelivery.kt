package com.example.antrean.verification

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.example.antrean.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DemoOtpDelivery(private val context: Context) : OtpDelivery {
    override suspend fun deliver(email: String, code: String): Boolean {
        Log.i(TAG, "Verification code for $email is $code")
        withContext(Dispatchers.Main) {
            Toast.makeText(
                context,
                context.getString(R.string.verification_code_sent_demo, email, code),
                Toast.LENGTH_LONG
            ).show()
        }
        return true
    }

    private companion object {
        const val TAG = "OtpDelivery"
    }
}
