package com.codethislab.penaltikicks

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale

@Composable
fun AnimatedSprite(
    sprites: List<ImageBitmap>,
    frameDuration: Int = 100 // milliseconds per frame
) {
    var currentFrame by remember { mutableStateOf(0) }
    var lastFrameTime by remember { mutableStateOf(System.currentTimeMillis()) }
    
    // Update frame based on time
    val currentTime = System.currentTimeMillis()
    if (currentTime - lastFrameTime > frameDuration) {
        currentFrame = (currentFrame + 1) % sprites.size
        lastFrameTime = currentTime
    }
    
    // Display current frame
    Image(
        bitmap = sprites.getOrNull(currentFrame) ?: sprites.firstOrNull() ?: return,
        contentDescription = null,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Fit
    )
}