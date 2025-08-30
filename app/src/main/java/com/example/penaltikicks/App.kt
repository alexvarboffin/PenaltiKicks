package com.example.penaltikicks

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.penaltikicks.game.AssetManager
import com.example.penaltikicks.game.GameViewModel
import com.example.penaltikicks.game.SoundManager
import com.example.penaltikicks.ui.screens.GameScreen
import com.example.penaltikicks.ui.screens.MenuScreen

@Composable
fun App() {
    val context = LocalContext.current
    
    // Load all assets and initialize managers once
    AssetManager.LoadAssets(context)
    
    LaunchedEffect(Unit) {
        SoundManager.initialize(context.applicationContext)
    }

    val navController = rememberNavController()
    val gameViewModel: GameViewModel = viewModel()

    NavHost(navController = navController, startDestination = "menu") {
        composable("menu") {
            MenuScreen(navController = navController, viewModel = gameViewModel)
        }
        composable("game") {
            GameScreen(navController = navController, viewModel = gameViewModel)
        }
    }
}
