package com.codethislab.penaltikicks

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    var gameState by mutableStateOf<GameState>(GameState.Loading)
        private set

    // Game state variables
    var score by mutableStateOf(0)
        private set
    var attempts by mutableStateOf(0)
        private set
    var maxAttempts by mutableStateOf(15)
        private set

    init {
        loadAssets()
    }

    private fun loadAssets() {
        // In a real implementation, this would load all assets asynchronously
        // For now, we'll just transition to the menu state
        viewModelScope.launch {
            // Simulate asset loading
            delay(1000)
            gameState = GameState.Menu
        }
    }

    fun startGame() {
        score = 0
        attempts = 0
        gameState = GameState.Playing
    }

    fun pauseGame() {
        if (gameState == GameState.Playing) {
            gameState = GameState.Paused
        }
    }

    fun resumeGame() {
        if (gameState == GameState.Paused) {
            gameState = GameState.Playing
        }
    }

    fun endGame() {
        gameState = GameState.GameOver
    }

    fun returnToMenu() {
        gameState = GameState.Menu
    }

    fun incrementScore(points: Int) {
        score += points
    }

    fun incrementAttempts() {
        attempts++
    }
}