package com.example.antrean.verification

import android.content.Context

class VerificationCodeStore(context: Context) {
    private val preferences = context.applicationContext
        .getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun save(email: String, code: String) {
        preferences.edit()
            .putString(KEY_EMAIL, email)
            .putString(KEY_CODE, code)
            .apply()
    }

    fun verify(email: String, input: String): Boolean {
        val storedEmail = preferences.getString(KEY_EMAIL, null)
        val storedCode = preferences.getString(KEY_CODE, null)
        return storedEmail != null &&
            storedCode != null &&
            storedEmail.equals(email, ignoreCase = true) &&
            storedCode == input
    }

    fun clear() {
        preferences.edit()
            .remove(KEY_EMAIL)
            .remove(KEY_CODE)
            .apply()
    }

    private companion object {
        const val PREFERENCES_NAME = "antrean_verification"
        const val KEY_EMAIL = "pending_email"
        const val KEY_CODE = "pending_code"
    }
}
