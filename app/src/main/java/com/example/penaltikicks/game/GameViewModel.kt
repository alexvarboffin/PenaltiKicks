package com.example.penaltikicks.game

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class GameState { MENU, PLAYING, PAUSED, GAME_OVER }
enum class BallStatus { IDLE, IN_FLIGHT, RESETTING }
data class BallState(
    val status: BallStatus = BallStatus.IDLE,
    val position: Offset = Offset.Zero,
    val velocity: Offset = Offset.Zero,
    val rotation: Float = 0f,
    val size: Float = 60f
)

data class GoalkeeperState(
    val animation: String = "gk_idle",
    val frame: Int = 0,
    val position: Offset = Offset.Zero
)

data class UiState(
    val gameState: GameState = GameState.MENU,
    val score: Int = 0,
    val lives: Int = 5,
    val ballState: BallState = BallState(),
    val goalkeeperState: GoalkeeperState = GoalkeeperState(),
    val goalRect: Rect = Rect.Zero
)

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private var lastFrameTime = 0L
    private var frameTimeAccumulator = 0f
    private val animationFrameDuration = 0.05f // 20 FPS

    fun setGoalRect(rect: Rect) {
        _uiState.update {
            it.copy(
                goalRect = rect,
                goalkeeperState = it.goalkeeperState.copy(position = rect.center.copy(y = rect.center.y - 20f))
            )
        }
    }

    fun startGame() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    gameState = GameState.PLAYING,
                    score = 0,
                    lives = 5,
                    ballState = BallState(status = BallStatus.IDLE),
                    goalkeeperState = GoalkeeperState(animation = "gk_idle")
                )
            }
        }
    }

    fun kick(startPosition: Offset, target: Offset) {
        if (_uiState.value.ballState.status != BallStatus.IDLE) return

        SoundManager.playSfx("kick")
        val kickPower = 1.8f
        val velocity = (target - startPosition) * kickPower
        
        val keeperAnimation = decideKeeperAnimation(target, _uiState.value.goalRect)

        _uiState.update {
            it.copy(
                ballState = it.ballState.copy(
                    status = BallStatus.IN_FLIGHT,
                    position = startPosition,
                    velocity = velocity
                ),
                goalkeeperState = it.goalkeeperState.copy(animation = keeperAnimation, frame = 0)
            )
        }
    }
    
    private fun decideKeeperAnimation(target: Offset, goalRect: Rect): String {
        val thirdOfGoal = goalRect.width / 3
        return when {
            target.x < goalRect.left + thirdOfGoal -> "gk_save_left"
            target.x > goalRect.right - thirdOfGoal -> "gk_save_right"
            else -> "gk_save_center"
        }
    }

    fun updateGame(currentTime: Long) {
        if (lastFrameTime == 0L) {
            lastFrameTime = currentTime
            return
        }
        val deltaTime = (currentTime - lastFrameTime) / 1_000_000_000f
        lastFrameTime = currentTime

        if (_uiState.value.gameState != GameState.PLAYING) return

        updateBallPosition(deltaTime)
        updateGoalkeeperAnimation(deltaTime)
    }

    private fun updateGoalkeeperAnimation(dt: Float) {
        frameTimeAccumulator += dt
        if (frameTimeAccumulator >= animationFrameDuration) {
            frameTimeAccumulator -= animationFrameDuration
            val gk = _uiState.value.goalkeeperState
            val anim = AssetManager.getAnimation(gk.animation)
            val nextFrame = (gk.frame + 1) % anim.size
            if (gk.animation != "gk_idle" && nextFrame == 0) {
                return
            }
            _uiState.update { it.copy(goalkeeperState = gk.copy(frame = nextFrame)) }
        }
    }

    private fun updateBallPosition(dt: Float) {
        val ball = _uiState.value.ballState
        if (ball.status != BallStatus.IN_FLIGHT) return

        val gravity = 980f
        val drag = 0.2f
        var newVelocity = ball.velocity.copy(y = ball.velocity.y + gravity * dt)
        newVelocity *= (1 - drag * dt)
        val newPosition = ball.position + newVelocity * dt
        val newRotation = ball.rotation + newVelocity.x * dt * 0.1f
        val ballRect = Rect(center = newPosition, radius = ball.size / 2)
        val goalRect = _uiState.value.goalRect

        val keeperRect = Rect(_uiState.value.goalkeeperState.position, 100f)
        if (keeperRect.overlaps(ballRect)) {
            ballMissed()
            return
        }

        if (goalRect.overlaps(ballRect)) {
            goalScored()
        } else if (newPosition.y < goalRect.bottom && newPosition.y > goalRect.top && !goalRect.contains(newPosition)) {
            ballMissed()
        } else if (newPosition.y < 0) {
            ballMissed()
        } else {
            _uiState.update {
                it.copy(
                    ballState = ball.copy(
                        position = newPosition,
                        velocity = newVelocity,
                        rotation = newRotation
                    )
                )
            }
        }
    }

    private fun goalScored() {
        SoundManager.playSfx("goal")
        _uiState.update {
            it.copy(
                score = it.score + 1,
                ballState = it.ballState.copy(status = BallStatus.RESETTING)
            )
        }
        resetRound()
    }

    private fun ballMissed() {
        SoundManager.playSfx("ball_saved")
        _uiState.update {
            val newLives = it.lives - 1
            it.copy(
                lives = newLives,
                gameState = if (newLives <= 0) GameState.GAME_OVER else it.gameState,
                ballState = it.ballState.copy(status = BallStatus.RESETTING)
            )
        }
        resetRound()
    }

    private fun resetRound() {
        viewModelScope.launch {
            kotlinx.coroutines.delay(1500)
            if (_uiState.value.gameState == GameState.PLAYING) {
                 _uiState.update {
                    it.copy(
                        ballState = it.ballState.copy(status = BallStatus.IDLE),
                        goalkeeperState = it.goalkeeperState.copy(animation = "gk_idle", frame = 0)
                    )
                }
            }
        }
    }

    fun pauseGame() {
        if (_uiState.value.gameState == GameState.PLAYING) {
            _uiState.update { it.copy(gameState = GameState.PAUSED) }
        }
    }

    fun resumeGame() {
        if (_uiState.value.gameState == GameState.PAUSED) {
            lastFrameTime = 0L
            _uiState.update { it.copy(gameState = GameState.PLAYING) }
        }
    }
    
    fun returnToMenu() {
        _uiState.update { it.copy(gameState = GameState.MENU) }
    }
}