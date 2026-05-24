package com.emulador.gameunlocker.data

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RankingManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("ranking_prefs", Context.MODE_PRIVATE)

    fun isRegistered(): Boolean {
        return prefs.getBoolean("is_registered", false)
    }

    fun registerUser(username: String, email: String) {
        prefs.edit()
            .putBoolean("is_registered", true)
            .putString("username", username)
            .putString("email", email)
            .apply()
    }

    fun getUsername(): String {
        return prefs.getString("username", "") ?: ""
    }
    
    fun getEmail(): String {
        return prefs.getString("email", "") ?: ""
    }
}
