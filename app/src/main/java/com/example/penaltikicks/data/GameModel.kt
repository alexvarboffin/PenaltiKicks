package com.example.penaltikicks.data

import androidx.compose.ui.graphics.ImageBitmap
import kotlinx.serialization.Serializable

// ... (Asset parsing classes remain the same)

// Data classes for representing the game state
data class GameState(
    val ball: GameObject? = null,
    val goalkeeper: GameObject? = null,
    val score: Int = 0,
    val attempts: Int = 0,
    val gameStatus: GameStatus = GameStatus.READY
)

enum class GameStatus {
    MENU, READY, KICKING, PAUSED, FINISHED
}

data class GameObject(
    val id: String,
    var x: Float,
    var y: Float,
    var vx: Float = 0f,
    var vy: Float = 0f,
    val width: Float,
    val height: Float,
    var currentFrame: ImageBitmap
)
