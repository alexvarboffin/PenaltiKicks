package com.example.penaltikicks

enum class GameState {
    STATE_INIT,
    STATE_PLAY,
    STATE_FINISH,
    STATE_PAUSE
}

class Game {
    private var gameState: GameState = GameState.STATE_INIT

    fun pause(pause: Boolean) {
        gameState = if (pause) GameState.STATE_PAUSE else GameState.STATE_PLAY
    }

    fun update() {
        when (gameState) {
            GameState.STATE_INIT -> {
                // Initialization logic here
                gameState = GameState.STATE_PLAY
            }
            GameState.STATE_PLAY -> {
                // Game logic here
            }
            GameState.STATE_FINISH -> {
                // Game over logic here
            }
            GameState.STATE_PAUSE -> {
                // Pause logic here
            }
        }
    }
}
