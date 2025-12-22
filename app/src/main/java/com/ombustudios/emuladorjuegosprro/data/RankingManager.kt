package com.ombustudios.emuladorjuegosprro.data

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

data class RankingUser(
    val rank: Int,
    val name: String,
    val points: Int,
    val isVerified: Boolean = false
)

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

    fun getDynamicRanking(): List<RankingUser> {
        val calendar = java.util.Calendar.getInstance()
        val currentWeek = calendar.get(java.util.Calendar.WEEK_OF_YEAR)
        val currentYear = calendar.get(java.util.Calendar.YEAR)
        val dayOfWeek = calendar.get(java.util.Calendar.DAY_OF_WEEK) // 1 (Sun) to 7 (Sat)
        val hourOfDay = calendar.get(java.util.Calendar.HOUR_OF_DAY)

        // Seed based on week and year so it's consistent for all users in the same week
        val seed = (currentYear * 100 + currentWeek).toLong()
        val random = java.util.Random(seed)

        // Base points for mock users
        val mockData = listOf(
            "ProPlayer_99" to 15000,
            "MasterFF" to 14500,
            "KellyFan" to 13000,
            "HeadshotKing" to 12000,
            "BooyahMaster" to 11000,
            "Alok_Power" to 10500,
            "ShadowNinja" to 9800,
            "GarenaGod" to 8500
        )

        // Calculate progress within the week to add dynamic points
        // Saturday and Sunday have higher activity
        val weeklyProgressFactor = (dayOfWeek - 1) * 24 + hourOfDay
        val totalWeekHours = 7 * 24
        val progress = weeklyProgressFactor.toFloat() / totalWeekHours.toFloat()

        return mockData.mapIndexed { index, data ->
            val (name, basePoints) = data
            // Each user grows differently
            val growthRate = 2000 + random.nextInt(3000) // 2k-5k growth per week
            val currentPoints = basePoints + (growthRate * progress).toInt()
            
            RankingUser(
                rank = index + 1,
                name = name,
                points = currentPoints,
                isVerified = index < 2 // Top 2 are verified
            )
        }
    }

    fun getCurrentWeekInfo(): String {
        val calendar = java.util.Calendar.getInstance()
        val week = calendar.get(java.util.Calendar.WEEK_OF_YEAR)
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        return "Season 8 - Week $week (Month $month)"
    }
}
