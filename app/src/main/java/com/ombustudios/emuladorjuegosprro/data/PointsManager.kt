package com.ombustudios.emuladorjuegosprro.data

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
}
