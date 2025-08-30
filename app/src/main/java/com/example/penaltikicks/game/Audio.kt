package com.example.penaltikicks.game

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.net.Uri
import android.util.Log
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.example.penaltikicks.data.AssetMap
import kotlinx.serialization.json.Json
import java.util.concurrent.ConcurrentHashMap

object Audio {

    private var soundPool: SoundPool? = null
    private var exoPlayer: ExoPlayer? = null

    private val soundPoolMap = ConcurrentHashMap<String, Int>()
    private val json = Json { ignoreUnknownKeys = true }
    private var isInitialized = false

    fun initialize(context: Context) {
        if (isInitialized) return

        // 1. Initialize SoundPool for SFX
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(10)
            .setAudioAttributes(audioAttributes)
            .build()

        // 2. Initialize ExoPlayer for Music
        exoPlayer = ExoPlayer.Builder(context).build()

        // 3. Load sounds based on the asset map
        try {
            val assetMapJson = context.assets.open("ASSET_MAP.json").bufferedReader().use { it.readText() }
            val assetMap = json.decodeFromString<AssetMap>(assetMapJson)

            // Load SFX
            assetMap.sounds.filter { it.value.type == "sfx" }.forEach { (key, assetInfo) ->
                val resourceName = assetInfo.dest.substringAfterLast('/').substringBeforeLast('.')
                val resId = context.resources.getIdentifier(resourceName, "raw", context.packageName)
                if (resId != 0) {
                    val soundId = soundPool?.load(context, resId, 1)
                    if (soundId != null) {
                        soundPoolMap[key] = soundId
                    }
                } else {
                    Log.w("Audio", "SFX resource not found for key: $key")
                }
            }

            // Prepare Music
            assetMap.sounds.filter { it.value.type == "music" }.forEach { (key, assetInfo) ->
                val resourceName = assetInfo.dest.substringAfterLast('/').substringBeforeLast('.')
                val resId = context.resources.getIdentifier(resourceName, "raw", context.packageName)
                if (resId != 0) {
                    val uri = Uri.parse("android.resource://${context.packageName}/$resId")
                    val mediaItem = MediaItem.fromUri(uri)
                    exoPlayer?.setMediaItem(mediaItem)
                    exoPlayer?.repeatMode = Player.REPEAT_MODE_ONE
                    exoPlayer?.prepare()
                    Log.i("Audio", "Music '$key' prepared.")
                } else {
                     Log.w("Audio", "Music resource not found for key: $key")
                }
            }

            isInitialized = true
            Log.i("Audio", "Audio initialization complete. ${soundPoolMap.size} SFX loaded.")
        } catch (e: Exception) {
            Log.e("Audio", "Failed to initialize audio", e)
        }
    }

    fun playSfx(key: String, volume: Float = 1.0f) {
        soundPoolMap[key]?.let {
            soundPool?.play(it, volume, volume, 1, 0, 1.0f)
        }
    }

    fun playMusic() {
        if (exoPlayer?.isPlaying == false) {
            exoPlayer?.play()
        }
    }

    fun pauseMusic() {
        if (exoPlayer?.isPlaying == true) {
            exoPlayer?.pause()
        }
    }

    fun release() {
        soundPool?.release()
        exoPlayer?.release()
        soundPool = null
        exoPlayer = null
        soundPoolMap.clear()
        isInitialized = false
        Log.i("Audio", "Audio resources released.")
    }
}
