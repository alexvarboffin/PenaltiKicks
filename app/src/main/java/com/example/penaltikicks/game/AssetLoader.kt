package com.example.penaltikicks.game

import android.content.Context
import android.graphics.Typeface
import android.util.Log
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.penaltikicks.data.AssetMap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import android.graphics.ImageDecoder
import android.os.Build

object AssetLoader {

    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadAndCacheAssets(context: Context) {
        withContext(Dispatchers.IO) {
            try {
                // 1. Read and parse the asset map
                val assetMapJson = context.assets.open("ASSET_MAP.json").bufferedReader().use { it.readText() }
                val assetMap = json.decodeFromString<AssetMap>(assetMapJson)

                // 2. Load images
                assetMap.images.forEach { (key, assetInfo) ->
                    try {
                        val resourceName = assetInfo.dest.substringAfterLast('/').substringBeforeLast('.')
                        val resourceId = context.resources.getIdentifier(resourceName, "drawable", context.packageName)
                        if (resourceId != 0) {
                            val source = ImageDecoder.createSource(context.resources, resourceId)
                            val bitmap = ImageDecoder.decodeBitmap(source)
                            Assets.images[key] = bitmap.asImageBitmap()
                        } else {
                            Log.w("AssetLoader", "Image resource not found for key: $key with name: $resourceName")
                        }
                    } catch (e: Exception) {
                        Log.e("AssetLoader", "Failed to load image: $key", e)
                    }
                }

                // 3. Load fonts
                assetMap.fonts.forEach { (key, assetInfo) ->
                    try {
                        val resourceName = assetInfo.dest.substringAfterLast('/').substringBeforeLast('.')
                        val resourceId = context.resources.getIdentifier(resourceName, "font", context.packageName)
                        if (resourceId != 0) {
                            val typeface = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                context.resources.getFont(resourceId)
                            } else {
                                // This fallback is not perfect, but necessary for older APIs
                                Typeface.createFromAsset(context.assets, assetInfo.dest.replace("res/font/", ""))
                            }
                            Assets.fonts[key] = FontFamily(Typeface(typeface))
                        } else {
                             Log.w("AssetLoader", "Font resource not found for key: $key with name: $resourceName")
                        }
                    } catch (e: Exception) {
                        Log.e("AssetLoader", "Failed to load font: $key", e)
                    }
                }

                // 4. Load animations (spritesheets)
                assetMap.animations.forEach { (key, animInfo) ->
                    try {
                        val frames = mutableListOf<ImageBitmap>()
                        var i = 0
                        while (true) {
                            val frameName = "${animInfo.dest_prefix}${i}" // Assuming format anim_name_0, anim_name_1 ...
                            val resourceId = context.resources.getIdentifier(frameName, "drawable", context.packageName)
                            if (resourceId == 0) {
                                if (i == 0) Log.w("AssetLoader", "Animation frames not found for prefix: ${animInfo.dest_prefix}")
                                break // No more frames
                            }
                            val source = ImageDecoder.createSource(context.resources, resourceId)
                            val bitmap = ImageDecoder.decodeBitmap(source)
                            frames.add(bitmap.asImageBitmap())
                            i++
                        }
                        if (frames.isNotEmpty()) {
                            Assets.animations[key] = frames
                        }
                    } catch (e: Exception) {
                        Log.e("AssetLoader", "Failed to load animation: $key", e)
                    }
                }

                Log.i("AssetLoader", "Asset loading complete. ${Assets.images.size} images, ${Assets.fonts.size} fonts, ${Assets.animations.size} animations.")

            } catch (e: Exception) {
                Log.e("AssetLoader", "Fatal error loading assets", e)
            }
        }
    }
}
