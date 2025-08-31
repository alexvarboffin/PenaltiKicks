package com.example.penaltikicks.game

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier

@Composable
fun GameEngine() {
    val context = LocalContext.current
    val gameViewModel: GameViewModel = viewModel()

    LaunchedEffect(Unit) {
        gameViewModel.loadAssets(context)
    }

    val gameState by gameViewModel.state.collectAsState()

    if (gameState.isLoading) {
        // Show a loading screen or an empty box
        Box(modifier = Modifier.fillMaxSize())
    } else {
        when (gameState.status) {
            GameStatus.MENU -> {
                MenuScreen(gameState, gameViewModel::onPlayClicked)
            }
            GameStatus.PLAY -> {
                // PlayScreen will be implemented here
            }
            GameStatus.RESULT -> {
                // ResultScreen will be implemented here
            }
        }
    }
}
