package com.taaha.galaxyspace.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys

class PinManager(context: Context) {

    private val prefs = EncryptedSharedPreferences.create(
        "galaxy_security",
        MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC),
        context,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun hasPin(): Boolean {
        return prefs.contains(KEY_PIN)
    }

    fun setPin(pin: String) {
        prefs.edit().putString(KEY_PIN, pin).apply()
    }

    fun verifyPin(pin: String): Boolean {
        return prefs.getString(KEY_PIN, null) == pin
    }

    companion object {
        private const val KEY_PIN = "space_pin"
    }
}
