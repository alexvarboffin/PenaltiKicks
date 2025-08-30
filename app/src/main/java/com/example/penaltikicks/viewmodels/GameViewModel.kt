package com.example.penaltikicks.viewmodels

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.penaltikicks.data.GameObject
import com.example.penaltikicks.data.GameState
import com.example.penaltikicks.data.GameStatus
import com.example.penaltikicks.game.Assets
import com.example.penaltikicks.game.Audio
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {

    private val _gameState = MutableStateFlow(createInitialState())
    val gameState = _gameState.asStateFlow()

    private var gkFrameIndex = 0
    private var goalRect = Rect.Zero

    companion object {
        private const val PHYSICS_TIMESTEP = 16L
        private const val DRAG_SENSITIVITY = 0.1f
        private const val FRICTION = 0.98f
    }

    init {
        viewModelScope.launch {
            gameLoop()
        }
    }

    fun setGoalRect(rect: Rect) {
        goalRect = rect
    }

    private suspend fun gameLoop() {
        while (true) {
            val currentState = _gameState.value
            if (currentState.gameStatus != GameStatus.PAUSED) {
                 if (currentState.gameStatus == GameStatus.KICKING) {
                    updateBallPosition()
                    updateGoalkeeperAnimation(Assets.animations["gk_save_center"])
                    checkCollisions()
                } else {
                    updateGoalkeeperAnimation(Assets.animations["gk_idle"])
                }
            }
            delay(PHYSICS_TIMESTEP)
        }
    }

    fun shootBall(dragVector: Offset) {
        if (_gameState.value.gameStatus != GameStatus.READY) return
        Audio.playSfx("sfx_kick")
        _gameState.update { it.copy(gameStatus = GameStatus.KICKING, ball = it.ball?.apply { vx = -dragVector.x * DRAG_SENSITIVITY; vy = -dragVector.y * DRAG_SENSITIVITY }) }
    }
    
    fun pauseGame() {
        if (_gameState.value.gameStatus != GameStatus.PAUSED) {
            _gameState.update { it.copy(gameStatus = GameStatus.PAUSED) }
        }
    }

    fun resumeGame() {
        if (_gameState.value.gameStatus == GameStatus.PAUSED) {
            _gameState.update { it.copy(gameStatus = GameStatus.READY) } // Or KICKING if it was paused mid-shot
        }
    }

    fun restartGame() {
        resetGame(true)
    }

    private fun checkCollisions() {
        val ball = _gameState.value.ball ?: return
        val gk = _gameState.value.goalkeeper ?: return

        val ballRect = Rect(Offset(ball.x, ball.y), Size(ball.width, ball.height))
        val gkRect = Rect(Offset(gk.x, gk.y), Size(gk.width, gk.height))

        if (goalRect.contains(ballRect.center)) {
            Audio.playSfx("sfx_goal")
            _gameState.update { it.copy(score = it.score + 1) }
            resetGame()
            return
        }

        if (ballRect.overlaps(gkRect)) {
            Audio.playSfx("sfx_ball_saved")
            resetGame()
            return
        }
        
        if (ball.y < 0 || ball.y > goalRect.bottom * 2) {
            resetGame()
        }
    }

    private fun updateBallPosition() { /* ... same as before ... */ }
    private fun updateGoalkeeperAnimation(animation: List<ImageBitmap>?) { /* ... same as before ... */ }

    private fun resetGame(fullReset: Boolean = false) {
        if (fullReset) {
             _gameState.value = createInitialState()
        } else {
            _gameState.update { 
                createInitialState().copy(score = it.score, attempts = it.attempts + 1)
            }
        }
    }

    private fun createInitialState(): GameState { /* ... same as before ... */ }
}
