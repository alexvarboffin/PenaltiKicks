package com.example.penaltikicks.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.penaltikicks.game.*
import com.example.penaltikicks.ui.composables.DialogButton
import com.example.penaltikicks.ui.composables.GameDialog
import kotlinx.coroutines.isActive

@Composable
fun GameScreen(navController: NavController, viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val density = LocalDensity.current.density

    // This Surface will ensure a solid, opaque background, hiding any previous screens.
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        LaunchedEffect(uiState.gameState) {
            if (uiState.gameState == GameState.PLAYING) {
                while (isActive) {
                    withFrameNanos { time ->
                        viewModel.updateGame(time)
                    }
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(uiState.ballState.status) {
                        if (uiState.ballState.status == BallStatus.IDLE) {
                            detectTapGestures { offset ->
                                val ballStartPosition = Offset(size.width / 2f, size.height * 0.85f)
                                viewModel.kick(ballStartPosition, offset)
                            }
                        }
                    }
            ) {
                val goalWidth = size.width * 0.8f
                val goalImage = AssetManager.getImage("goal.png")
                val goalHeight = goalWidth * (goalImage.height.toFloat() / goalImage.width.toFloat())
                val goalRect = Rect(
                    left = (size.width - goalWidth) / 2,
                    top = size.height * 0.15f,
                    right = (size.width + goalWidth) / 2,
                    bottom = (size.height * 0.15f) + goalHeight
                )
                viewModel.setGoalRect(goalRect)

                drawBackground()
                drawGoalkeeper(uiState.goalkeeperState)

                val ballState = uiState.ballState
                if (ballState.status == BallStatus.IN_FLIGHT) {
                    drawBall(ballState.position, ballState.rotation, ballState.size * density)
                } else if (ballState.status == BallStatus.IDLE) {
                    drawStartBall(Offset(size.width / 2f, size.height * 0.85f))
                }
            }

            GameUI(uiState = uiState, onPauseClicked = { viewModel.pauseGame() })

            // Dialogs
            if (uiState.gameState == GameState.PAUSED) {
                GameDialog(title = "PAUSED", onDismiss = { viewModel.resumeGame() }) {
                    Row {
                        DialogButton(image = AssetManager.getImage("but_continue.png"), onClick = { viewModel.resumeGame() })
                        Spacer(modifier = Modifier.width(20.dp))
                        DialogButton(image = AssetManager.getImage("but_home.png"), onClick = {
                            viewModel.returnToMenu()
                            navController.popBackStack()
                        })
                    }
                }
            }

            if (uiState.gameState == GameState.GAME_OVER) {
                GameDialog(title = "GAME OVER", onDismiss = {}) {
                    Text(text = "FINAL SCORE: ${uiState.score}", color = Color.White, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row {
                        DialogButton(image = AssetManager.getImage("but_restart.png"), onClick = { viewModel.startGame() })
                        Spacer(modifier = Modifier.width(20.dp))
                        DialogButton(image = AssetManager.getImage("but_home.png"), onClick = {
                            viewModel.returnToMenu()
                            navController.popBackStack()
                        })
                    }
                }
            }
        }
    }
}

// All other functions in the file remain the same.
@Composable
private fun BoxScope.GameUI(uiState: UiState, onPauseClicked: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .align(Alignment.TopCenter)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "SCORE: ${uiState.score}",
            fontFamily = AssetManager.getFontFamily(),
            fontSize = 24.sp,
            color = Color.White
        )
        Row {
            repeat(uiState.lives) {
                Image(
                    bitmap = AssetManager.getImage("start_ball.png"),
                    contentDescription = "Life",
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
    Image(
        bitmap = AssetManager.getImage("but_pause.png"),
        contentDescription = "Pause Button",
        modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(16.dp)
            .size(48.dp)
            .clickable(onClick = onPauseClicked)
    )
}

private fun DrawScope.drawGoalkeeper(state: GoalkeeperState) {
    val animation = AssetManager.getAnimation(state.animation)
    val frame = animation[state.frame.coerceIn(0, animation.size - 1)]
    val gkSize = IntSize(300, 300)

    drawImage(
        image = frame,
        dstOffset = IntOffset(
            (state.position.x - gkSize.width / 2).toInt(),
            (state.position.y - gkSize.height / 2).toInt()
        ),
        dstSize = gkSize
    )
}
private fun DrawScope.drawBackground() {
    val bgImage = AssetManager.getImage("bg_game.jpg")
    drawImage(bgImage, dstSize = IntSize(size.width.toInt(), size.height.toInt()))
}

private fun DrawScope.drawGoal(goalRect: Rect) {
    val goalImage = AssetManager.getImage("goal.png")
    drawImage(
        image = goalImage,
        dstOffset = IntOffset(goalRect.left.toInt(), goalRect.top.toInt()),
        dstSize = IntSize(goalRect.width.toInt(), goalRect.height.toInt())
    )
}

private fun DrawScope.drawBall(position: Offset, rotation: Float, size: Float) {
    val ballImage = AssetManager.getImage("ball.png")
    val shadowImage = AssetManager.getImage("ball_shadow.png")
    val ballSize = IntSize(size.toInt(), size.toInt())
    val shadowSize = IntSize((size * 1.2f).toInt(), (size * 0.6f).toInt())
    drawImage(
        image = shadowImage,
        dstOffset = IntOffset(
            (position.x - shadowSize.width / 2).toInt(),
            (this.size.height * 0.9f).toInt()
        ),
        dstSize = shadowSize
    )
    withTransform({
        translate(left = position.x, top = position.y)
        rotate(degrees = rotation, pivot = Offset.Zero)
        translate(left = -ballSize.width / 2f, top = -ballSize.height / 2f)
    }) {
        drawImage(
            image = ballImage,
            dstSize = ballSize
        )
    }
}

private fun DrawScope.drawStartBall(position: Offset) {
    val ballImage = AssetManager.getImage("start_ball.png")
    val ballSize = IntSize(150, 150)
    drawImage(
        image = ballImage,
        dstOffset = IntOffset(
            (position.x - ballSize.width / 2).toInt(),
            (position.y - ballSize.height / 2).toInt()
        ),
        dstSize = ballSize
    )
}
