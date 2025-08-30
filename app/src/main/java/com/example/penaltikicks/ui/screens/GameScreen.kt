package com.example.penaltikicks.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.penaltikicks.data.GameStatus
import com.example.penaltikicks.game.Assets
import com.example.penaltikicks.game.Audio
import com.example.penaltikicks.utils.drawImage
import com.example.penaltikicks.viewmodels.GameViewModel

@Composable
fun GameScreen(onNavigateToMenu: () -> Unit, gameViewModel: GameViewModel = viewModel()) {
    val gameState by gameViewModel.gameState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize().pointerInput(Unit) { /* ... */ }) { /* ... */ }

        // UI Overlay
        GameUI(gameState = gameState, 
            onPause = { gameViewModel.pauseGame() }, 
            onRestart = { gameViewModel.restartGame() },
            onBack = onNavigateToMenu
        )

        if (gameState.gameStatus == GameStatus.PAUSED) {
            PauseOverlay(onResume = { gameViewModel.resumeGame() })
        }
    }
}

@Composable
fun GameUI(gameState: com.example.penaltikicks.data.GameState, onPause: () -> Unit, onRestart: () -> Unit, onBack: () -> Unit) {
    val scoreFont = Assets.fonts["trade_gothic_bold"]?.let { FontFamily(it) }

    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Score
        Text(
            text = "SCORE: ${gameState.score} / ${gameState.attempts}",
            modifier = Modifier.align(Alignment.TopCenter),
            style = TextStyle(fontFamily = scoreFont, fontSize = 24.sp, color = Color.White, fontWeight = FontWeight.Bold)
        )

        // Controls
        Row(modifier = Modifier.align(Alignment.TopEnd)) {
            Assets.images["img_but_pause"]?.let { Image(it, "Pause", Modifier.clickable(onClick = onPause)) }
            Spacer(Modifier.width(8.dp))
            Assets.images["img_but_restart"]?.let { Image(it, "Restart", Modifier.clickable(onClick = onRestart)) }
        }
        
        // Back button (temp)
        // ...
    }
}

@Composable
fun PauseOverlay(onResume: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.6f)), contentAlignment = Alignment.Center) {
        Assets.images["img_but_continue"]?.let {
            Image(it, "Continue", modifier = Modifier.clickable(onClick = onResume))
        }
    }
}
