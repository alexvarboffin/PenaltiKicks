package com.example.penaltikicks

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntSize

@Composable
fun GameScreen() {
    val game = remember { Game() }

    LaunchedEffect(Unit) {
        while (true) {
            game.update()
            delay(16)
        }
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        val backgroundImage = ImageBitmap.imageResource(id = R.drawable.bg_game)
        drawImage(
            image = backgroundImage,
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }
}
