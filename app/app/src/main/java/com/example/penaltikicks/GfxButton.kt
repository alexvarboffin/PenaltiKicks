package com.example.penaltikicks

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap

@Composable
fun GfxButton(image: ImageBitmap, onClick: () -> Unit) {
    Image(
        bitmap = image,
        contentDescription = null,
        modifier = Modifier.clickable(onClick = onClick)
    )
}
