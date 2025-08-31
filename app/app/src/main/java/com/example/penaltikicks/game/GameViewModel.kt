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

class GameViewModel : ViewModel() {

    private val _state = MutableStateFlow(GameState())
    val state = _state.asStateFlow()

    fun loadAssets(context: Context) {
        viewModelScope.launch {
            _state.value = _state.value.copy(
                background = context.loadImage(R.drawable.bg_menu),
                playButton = context.loadImage(R.drawable.but_play)
            )
        }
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
        Box(modifier = Modifier.fillMaxSize().paint(painter = androidx.compose.ui.graphics.painter.BitmapPainter(it), contentScale = ContentScale.FillBounds)) {
            // TODO: Add play button
        }
    }
}
