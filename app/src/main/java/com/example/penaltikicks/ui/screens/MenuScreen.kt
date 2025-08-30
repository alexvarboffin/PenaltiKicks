package com.example.penaltikicks.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.penaltikicks.game.AssetManager
import com.example.penaltikicks.game.GameViewModel
import com.example.penaltikicks.game.SoundManager

@Composable
fun MenuScreen(navController: NavController, viewModel: GameViewModel) {
    LaunchedEffect(Unit) {
        SoundManager.playMusic()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            bitmap = AssetManager.getImage("bg_menu.jpg"),
            contentDescription = "Menu Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Image(
            bitmap = AssetManager.getImage("but_play.png"),
            contentDescription = "Play Button",
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = 100.dp)
                .size(180.dp, 80.dp)
                .clickable {
                    SoundManager.playSfx("click")
                    viewModel.startGame()
                    navController.navigate("game") {
                        popUpTo("menu") { inclusive = true }
                    }
                }
        )
    }
}