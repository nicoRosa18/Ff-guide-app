package com.emulador.gameunlocker.data.content

enum class PlayerLevel {
    BEGINNER,
    INTERMEDIATE,
    COMPETITIVE
}

enum class ImprovementGoal {
    AIM,
    HUD,
    LOADOUTS,
    MAPS,
    ROLES,
    RANKED,
    TRAINING
}

data class GuideSummary(
    val id: String,
    val title: String,
    val description: String,
    val levels: Set<PlayerLevel>,
    val goals: Set<ImprovementGoal>,
    val patchSensitive: Boolean = false,
    val reviewedAt: String? = null
)

data class GuideDetail(
    val id: String,
    val title: String,
    val summary: String,
    val quickWins: List<String>,
    val drills: List<String>,
    val commonMistakes: List<String>,
    val checkpoints: List<String>,
    val premiumHook: String? = null
)

data class TrainingRoutineSummary(
    val id: String,
    val title: String,
    val minutes: Int,
    val levels: Set<PlayerLevel>,
    val steps: List<String>
)
