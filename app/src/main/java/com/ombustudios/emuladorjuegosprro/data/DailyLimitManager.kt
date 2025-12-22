package com.ombustudios.emuladorjuegosprro.data

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DailyLimitManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("daily_limits_prefs", Context.MODE_PRIVATE)
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    
    companion object {
        const val DEFAULT_DAILY_LIMIT = 3
    }

    data class LimitState(
        val remainingPlays: Int,
        val maxPlays: Int
    )
    
    
    private val _remainingPlays = MutableStateFlow<Map<String, Int>>(emptyMap())
    val remainingPlays: StateFlow<Map<String, Int>> = _remainingPlays

    fun canPlay(gameId: String): Boolean {
        return getRemainingPlays(gameId) > 0
    }

    fun getRemainingPlays(gameId: String): Int {
        val today = getCurrentDate()
        val lastPlayDate = prefs.getString("${gameId}_date", "")
        
        // Reset if new day
        if (lastPlayDate != today) {
            resetPlaysForGame(gameId, today)
            return DEFAULT_DAILY_LIMIT
        }
        
        val playsUsed = prefs.getInt("${gameId}_plays_used", 0)
        val extraPlays = prefs.getInt("${gameId}_extra_plays", 0)
        val totalAvailable = DEFAULT_DAILY_LIMIT + extraPlays
        
        return (totalAvailable - playsUsed).coerceAtLeast(0)
    }

    fun getLimitState(gameId: String): LimitState {
        return LimitState(
            remainingPlays = getRemainingPlays(gameId),
            maxPlays = DEFAULT_DAILY_LIMIT + prefs.getInt("${gameId}_extra_plays", 0)
        )
    }

    fun decrementPlay(gameId: String) {
        usePlay(gameId)
    }


    fun usePlay(gameId: String) {
        val today = getCurrentDate()
        val lastPlayDate = prefs.getString("${gameId}_date", "")
        
        // Reset if new day
        if (lastPlayDate != today) {
            resetPlaysForGame(gameId, today)
        }
        
        val playsUsed = prefs.getInt("${gameId}_plays_used", 0)
        prefs.edit()
            .putInt("${gameId}_plays_used", playsUsed + 1)
            .putString("${gameId}_date", today)
            .apply()
        
        updateRemainingPlaysFlow(gameId)
    }

    fun addExtraPlay(gameId: String) {
        val today = getCurrentDate()
        val lastPlayDate = prefs.getString("${gameId}_date", "")
        
        // Reset if new day
        if (lastPlayDate != today) {
            resetPlaysForGame(gameId, today)
        }
        
        val extraPlays = prefs.getInt("${gameId}_extra_plays", 0)
        prefs.edit()
            .putInt("${gameId}_extra_plays", extraPlays + 1)
            .putString("${gameId}_date", today)
            .apply()
        
        updateRemainingPlaysFlow(gameId)
    }

    private fun resetPlaysForGame(gameId: String, newDate: String) {
        prefs.edit()
            .putInt("${gameId}_plays_used", 0)
            .putInt("${gameId}_extra_plays", 0)
            .putString("${gameId}_date", newDate)
            .apply()
    }

    private fun updateRemainingPlaysFlow(gameId: String) {
        val currentMap = _remainingPlays.value.toMutableMap()
        currentMap[gameId] = getRemainingPlays(gameId)
        _remainingPlays.value = currentMap
    }

    private fun getCurrentDate(): String {
        return dateFormat.format(Date())
    }
}
