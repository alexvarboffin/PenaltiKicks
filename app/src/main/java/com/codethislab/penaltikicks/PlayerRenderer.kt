package com.codethislab.penaltikicks

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.codethislab.penaltikicks.ui.theme.PlayerSkin

@Composable
fun Player(player: Player, sprites: List<ImageBitmap>) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawPlayer(player, sprites)
    }
}

fun DrawScope.drawPlayer(player: Player, sprites: List<ImageBitmap>) {
    // Get the current frame
    val frame = sprites.getOrNull(player.currentFrame) ?: return
    
    // Draw the player sprite
    drawImage(
        image = frame,
        topLeft = Offset(player.position.x - frame.width / 2, player.position.y - frame.height / 2)
    )
}