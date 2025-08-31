package com.example.penaltikicks

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap

@Composable
fun Toggle(image1: ImageBitmap, image2: ImageBitmap, onToggle: (Boolean) -> Unit) {
    var toggled by remember { mutableStateOf(false) }

    Image(
        bitmap = if (toggled) image2 else image1,
        contentDescription = null,
        modifier = Modifier.clickable {
            toggled = !toggled
            onToggle(toggled)
        }
    )
}
