package com.example.penaltikicks.ui.screens

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.penaltikicks.game.Assets
import com.example.penaltikicks.game.Audio

@Composable
fun MenuScreen(onNavigateToGame: () -> Unit) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        Audio.playMusic()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Assets.images["img_bg_menu"]?.let {
            Image(
                bitmap = it,
                contentDescription = "Menu Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Assets.images["img_logo_ctl"]?.let {
                Image(
                    bitmap = it,
                    contentDescription = "Logo"
                )
            }

            Spacer(modifier = Modifier.height(64.dp))

            // Play Button
            Assets.images["img_but_play"]?.let {
                Image(
                    bitmap = it,
                    contentDescription = "Play Button",
                    modifier = Modifier
                        .width(200.dp)
                        .height(80.dp)
                        .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) {
                            Audio.playSfx("sfx_click")
                            onNavigateToGame()
                        }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Exit Button
            Assets.images["img_but_exit"]?.let {
                Image(
                    bitmap = it,
                    contentDescription = "Exit Button",
                    modifier = Modifier
                        .width(200.dp)
                        .height(80.dp)
                        .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) {
                            Audio.playSfx("sfx_click")
                            (context as? Activity)?.finish()
                        }
                )
            }
        }
    }
}
