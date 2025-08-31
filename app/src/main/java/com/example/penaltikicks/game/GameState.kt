package com.example.penaltikicks.game

import androidx.compose.runtime.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap


enum class GameStatus {
    MENU,
    PLAY, 
    RESULT
}

data class Ball(    
    val image: ImageBitmap,
    var pos: Offset,
    var speed: Offset,
    var rotation: Float = 0f
)

data class Player(    
    val image: ImageBitmap,
    var pos: Offset
)

data class Goalie(    
    val idle: List<ImageBitmap>,
    var pos: Offset,
    var currentFrame: Int = 0
)

data class GameState(
    var isLoading: Boolean = true,
    var status: GameStatus = GameStatus.MENU,
    var background: ImageBitmap? = null,
    var playButton: ImageBitmap? = null,
    var ball: Ball? = null,
    var player: Player? = null,
    var goalie: Goalie? = null,
    var score: Int = 0,
    var attempts: Int = 0
)
