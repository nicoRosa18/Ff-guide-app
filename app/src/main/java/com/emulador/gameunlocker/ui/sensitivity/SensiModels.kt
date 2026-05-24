package com.emulador.gameunlocker.ui.sensitivity

enum class DevicePerformance { LIMITED, STABLE, HIGH }
enum class ScreenSize { SMALL, MEDIUM, LARGE }
enum class ControlStyle { TWO_FINGERS, THREE_FINGERS, FOUR_PLUS_FINGERS }
enum class HudPreference { BALANCED, DRAG_HEADSHOT, PRECISE_SCOPE }
enum class PlayStyle { RUSHER, SUPPORT, ANCHOR }
enum class CombatRange { CLOSE, BALANCED, LONG }
enum class AimingProblem { NONE, AIM_STAYS_LOW, OVERSHOOTS_HEAD, DRAG_SHAKES, TRACKING_BREAKS }
enum class PlayerLevelChoice { BEGINNER, INTERMEDIATE, COMPETITIVE }

data class SensiProfile(
    val devicePerformance: DevicePerformance,
    val screenSize: ScreenSize,
    val controlStyle: ControlStyle,
    val hudPreference: HudPreference,
    val playStyle: PlayStyle,
    val combatRange: CombatRange,
    val aimingProblem: AimingProblem,
    val playerLevel: PlayerLevelChoice?
)

data class SensitivityValues(
    val general: Int,
    val redDot: Int,
    val twoXScope: Int,
    val fourXScope: Int,
    val sniperScope: Int,
    val freeLook: Int
)

data class SensiVariant(
    val title: String,
    val focus: String,
    val values: SensitivityValues
)

data class SensiCalibrationStep(
    val whenThisHappens: String,
    val adjustment: String
)

data class SensiRecommendation(
    val presetId: String,
    val title: String,
    val explanation: String,
    val quickTestInstruction: String,
    val baseValues: SensitivityValues,
    val calibrationPlan: List<SensiCalibrationStep>,
    val advancedVariants: List<SensiVariant>
)
