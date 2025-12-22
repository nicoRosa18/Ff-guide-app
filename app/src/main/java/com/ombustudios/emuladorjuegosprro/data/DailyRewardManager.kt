package com.ombustudios.emuladorjuegosprro.data

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

data class DailyReward(
    val day: Int,
    val points: Int,
    val isClaimed: Boolean
)

@Singleton
class DailyRewardManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val pointsManager: PointsManager
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("daily_rewards_prefs", Context.MODE_PRIVATE)
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    
    private val _currentStreak = MutableStateFlow(getCurrentStreak())
    val currentStreak: StateFlow<Int> = _currentStreak
    
    private val _canClaimToday = MutableStateFlow(canClaimTodayReward())
    val canClaimToday: StateFlow<Boolean> = _canClaimToday

    companion object {
        private val REWARD_SCHEDULE = mapOf(
            1 to 50,
            2 to 75,
            3 to 100,
            4 to 150,
            5 to 200,
            6 to 300,
            7 to 500
        )
    }

    fun getTodayReward(): DailyReward? {
        if (!canClaimTodayReward()) return null
        
        val streak = getCurrentStreak() + 1 // Next day in streak
        val day = ((streak - 1) % 7) + 1 // Cycle through 1-7
        val points = REWARD_SCHEDULE[day] ?: 50
        
        return DailyReward(day, points, false)
    }

    fun claimReward(): Boolean {
        val reward = getTodayReward() ?: return false
        
        val today = getCurrentDate()
        pointsManager.earnPoints(reward.points)
        
        prefs.edit()
            .putString("last_claim_date", today)
            .putInt("current_streak", getCurrentStreak() + 1)
            .apply()
        
        _currentStreak.value = getCurrentStreak()
        _canClaimToday.value = false
        
        return true
    }

    private fun canClaimTodayReward(): Boolean {
        val today = getCurrentDate()
        val lastClaimDate = prefs.getString("last_claim_date", "")
        return lastClaimDate != today
    }

    private fun getCurrentStreak(): Int {
        val today = getCurrentDate()
        val lastClaimDate = prefs.getString("last_claim_date", "") ?: ""
        
        if (lastClaimDate.isEmpty()) {
            return 0
        }
        
        val yesterday = getYesterdayDate()
        
        return when {
            lastClaimDate == today -> prefs.getInt("current_streak", 0)
            lastClaimDate == yesterday -> prefs.getInt("current_streak", 0)
            else -> {
                // Streak broken, reset
                prefs.edit().putInt("current_streak", 0).apply()
                0
            }
        }
    }

    private fun getCurrentDate(): String {
        return dateFormat.format(Date())
    }

    private fun getYesterdayDate(): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        return dateFormat.format(calendar.time)
    }

    fun getNextRewards(count: Int = 7): List<DailyReward> {
        val streak = getCurrentStreak()
        val rewards = mutableListOf<DailyReward>()
        
        for (i in 1..count) {
            val futureStreak = streak + i
            val day = ((futureStreak - 1) % 7) + 1
            val points = REWARD_SCHEDULE[day] ?: 50
            val isClaimed = i == 1 && !canClaimTodayReward()
            
            rewards.add(DailyReward(day, points, isClaimed))
        }
        
        return rewards
    }
}
