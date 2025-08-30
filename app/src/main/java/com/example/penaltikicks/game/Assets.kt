package com.example.penaltikicks.game

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.text.font.FontFamily
import java.util.concurrent.ConcurrentHashMap

object Assets {
    val images = ConcurrentHashMap<String, ImageBitmap>()
    val animations = ConcurrentHashMap<String, List<ImageBitmap>>()
    val fonts = ConcurrentHashMap<String, FontFamily>()
}