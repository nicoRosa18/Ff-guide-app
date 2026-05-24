package com.emulador.gameunlocker.data.content

enum class MapTempo {
    SLOW,
    BALANCED,
    FAST
}

data class MapPointOfInterest(
    val name: String,
    val x: Float,
    val y: Float,
    val risk: Int
)

data class CompetitiveMapDetail(
    val id: String,
    val name: String,
    val sizeLabel: String,
    val tempo: MapTempo,
    val summary: String,
    val bestFor: String,
    val terrain: List<String>,
    val pointsOfInterest: List<MapPointOfInterest>,
    val hotDrops: List<String>,
    val lootPlan: List<String>,
    val rotationPlan: List<String>
)

