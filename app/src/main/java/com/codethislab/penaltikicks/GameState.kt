package com.codethislab.penaltikicks

sealed class GameState {
    object Loading : GameState()
    object Menu : GameState()
    object Playing : GameState()
    object Paused : GameState()
    object GameOver : GameState()
}