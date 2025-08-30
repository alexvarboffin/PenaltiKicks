package com.codethislab.penaltikicks

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import java.io.IOException

object AssetManager {
    private lateinit var context: Context
    
    fun initialize(context: Context) {
        this.context = context
    }
    
    fun loadSprite(fileName: String): ImageBitmap {
        return try {
            context.assets.open("sprites/$fileName").use { inputStream ->
                val bitmap = BitmapFactory.decodeStream(inputStream)
                bitmap.asImageBitmap()
            }
        } catch (e: IOException) {
            e.printStackTrace()
            // Return a default bitmap or throw an exception
            throw RuntimeException("Failed to load sprite: $fileName", e)
        }
    }
    
    fun loadSprites(prefix: String, count: Int): List<ImageBitmap> {
        val sprites = mutableListOf<ImageBitmap>()
        for (i in 0 until count) {
            try {
                val sprite = loadSprite("${prefix}_${i}.png")
                sprites.add(sprite)
            } catch (e: Exception) {
                // If a sprite fails to load, we might want to add a placeholder or just continue
                e.printStackTrace()
            }
        }
        return sprites
    }
    
    fun loadSound(fileName: String): Int {
        // In a real implementation, this would load audio files
        // For now, we'll just return a placeholder
        return 0
    }
}