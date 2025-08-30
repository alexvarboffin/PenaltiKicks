package com.codethislab.penaltikicks

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.codethislab.penaltikicks.ui.theme.GoalkeeperUniform

@Composable
fun Goalkeeper(goalkeeper: Goalkeeper, sprites: Map<GoalkeeperState, List<ImageBitmap>>) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawGoalkeeper(goalkeeper, sprites)
    }
}

fun DrawScope.drawGoalkeeper(goalkeeper: Goalkeeper, sprites: Map<GoalkeeperState, List<ImageBitmap>>) {
    // Get the appropriate sprite list for the current state
    val spriteList = sprites[goalkeeper.state] ?: return
    
    // Get the current frame
    val frame = spriteList.getOrNull(goalkeeper.currentFrame) ?: return
    
    // Draw the goalkeeper sprite
    drawImage(
        image = frame,
        topLeft = Offset(goalkeeper.position.x - frame.width / 2, goalkeeper.position.y - frame.height / 2)
    )
}