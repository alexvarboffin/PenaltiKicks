package com.example.penaltikicks.game

import android.content.Context
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.penaltikicks.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.graphics.BitmapFactory
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.clickable
import androidx.compose.ui.Alignment
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class GameViewModel : ViewModel() {

    private val _state = MutableStateFlow(GameState())
    val state = _state.asStateFlow()

    fun loadAssets(context: Context) {
        _state.value = _state.value.copy(
            background = context.loadImage(R.drawable.bg_menu),
            playButton = context.loadImage(R.drawable.but_play)
        )
    }

    fun onPlayClicked() {
        _state.value = _state.value.copy(status = GameStatus.PLAY)
        // Here we would load game assets
    }
}

fun Context.loadImage(resId: Int): ImageBitmap {
    return BitmapFactory.decodeResource(resources, resId).asImageBitmap()
}

@Composable
fun MenuScreen(gameState: GameState, onPlayClick: () -> Unit) {
    gameState.background?.let {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .paint(
                    painter = androidx.compose.ui.graphics.painter.BitmapPainter(it),
                    contentScale = ContentScale.FillBounds
                ),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            gameState.playButton?.let { playButton ->
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .size(200.dp, 100.dp)
                        .background(Color.Red)
                        .clickable(onClick = onPlayClick)
                )
            }
        }
    }
}
