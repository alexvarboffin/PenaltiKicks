package com.example.penaltikicks

import androidx.compose.runtime.*
import com.example.penaltikicks.ui.screens.GameScreen
import com.example.penaltikicks.ui.screens.MenuScreen

sealed class Screen {
    object Menu : Screen()
    object Game : Screen()
}

@Composable
fun App() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Menu) }

    when (currentScreen) {
        is Screen.Menu -> {
            MenuScreen(onNavigateToGame = { currentScreen = Screen.Game })
        }
        is Screen.Game -> {
            GameScreen(onNavigateToMenu = { currentScreen = Screen.Menu })
        }
    }
}