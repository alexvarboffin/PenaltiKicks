package com.codethislab.penaltikicks

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.codethislab.penaltikicks.R

@Composable
fun MenuScreen(
    onPlayClick: () -> Unit,
    background: ImageBitmap
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Background image
        Image(
            bitmap = background,
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
        
        // Play button
        Button(
            onClick = onPlayClick,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 50.dp)
        ) {
            Text(stringResource(R.string.play_button))
        }
    }
}