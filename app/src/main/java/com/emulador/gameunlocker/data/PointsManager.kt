package com.emulador.gameunlocker.data

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PointsManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("points_prefs", Context.MODE_PRIVATE)
    
    private val _points = MutableStateFlow(getPointsFromPrefs())
    val points: StateFlow<Int> = _points

    fun earnPoints(amount: Int) {
        val current = _points.value
        val newBalance = current + amount
        updatePoints(newBalance)
    }

    fun earnRandomPoints(): Int {
        val current = _points.value
        val earned = if (current < 75) {
            (1..4).random()
        } else {
            (1..2).random()
        }
        val newBalance = current + earned
        updatePoints(newBalance)
        return earned
    }

    fun spendPoints(amount: Int): Boolean {
        val current = _points.value
        if (current >= amount) {
            val newBalance = current - amount
            updatePoints(newBalance)
            return true
        }
        return false
    }

    private fun updatePoints(newBalance: Int) {
        _points.value = newBalance
        prefs.edit().putInt("balance", newBalance).apply()
    }

    private fun getPointsFromPrefs(): Int {
        return prefs.getInt("balance", 0) // Default 0 points
    }
    fun isRateUsClaimed(): Boolean {
        return prefs.getBoolean("rate_us_claimed", false)
    }

    fun setRateUsClaimed() {
        prefs.edit().putBoolean("rate_us_claimed", true).apply()
    }
}
