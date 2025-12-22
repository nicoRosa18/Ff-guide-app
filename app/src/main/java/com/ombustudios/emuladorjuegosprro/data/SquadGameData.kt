package com.ombustudios.emuladorjuegosprro.data

import androidx.compose.ui.graphics.Color

enum class GateType {
    MULTIPLY, ADD, SUBTRACT, DIVIDE
}

data class Point3D(
    val x: Float,
    val y: Float,
    val z: Float
)

data class Gate(
    val id: Long,
    val position: Point3D, // x: -1.0 to 1.0, z: depth
    val width: Float,
    val height: Float,
    val type: GateType,
    val value: Int,
    val color: Color,
    val rowId: Long = 0L // To link paired gates
)

data class Obstacle(
    val id: Long,
    val position: Point3D,
    val radius: Float
)

data class SquadMember(
    val id: Long,
    val offset: Point3D, // Relative to squad center
    val animationOffset: Float = 0f // 0.0 to 1.0 for running cycle
)

data class GameState(
    val isPlaying: Boolean = false,
    val isGameOver: Boolean = false,
    val squadSize: Int = 1,
    val squadPosition: Point3D = Point3D(0f, 0f, 0f), // Player is usually at Z=0 or fixed Z
    val score: Int = 0,
    val gates: List<Gate> = emptyList(),
    val obstacles: List<Obstacle> = emptyList(),
    val speed: Float = 0.1f, // Z-units per tick
    val roadWidth: Float = 4.0f // World units
)
