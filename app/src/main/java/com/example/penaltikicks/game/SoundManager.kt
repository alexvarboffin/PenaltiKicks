package com.example.penaltikicks.game

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.example.penaltikicks.R

object SoundManager {

    private var soundPool: SoundPool? = null
    private var exoPlayer: ExoPlayer? = null

    private val sfxNameMap = mapOf(
        "ball_saved" to R.raw.ball_saved,
        "click" to R.raw.click,
        "drop_bounce_grass" to R.raw.drop_bounce_grass,
        "goal" to R.raw.goal,
        "kick" to R.raw.kick,
        "pole" to R.raw.pole
    )
    private val musicId = R.raw.soundtrack

    private val sfxIdMap = mutableMapOf<String, Int>()
    private var musicLoaded = false

    fun initialize(context: Context) {
        if (soundPool == null) {
            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            soundPool = SoundPool.Builder()
                .setMaxStreams(5)
                .setAudioAttributes(audioAttributes)
                .build()

            sfxNameMap.forEach { (name, resId) ->
                val soundId = soundPool!!.load(context, resId, 1)
                sfxIdMap[name] = soundId
            }
        }

        if (exoPlayer == null) {
            exoPlayer = ExoPlayer.Builder(context).build().apply {
                val mediaItem = MediaItem.fromUri("android.resource://${context.packageName}/$musicId")
                setMediaItem(mediaItem)
                repeatMode = Player.REPEAT_MODE_ONE
                prepare()
                musicLoaded = true
            }
        }
    }

    fun playSfx(name: String) {
        val soundId = sfxIdMap[name]
        soundId?.let {
            soundPool?.play(it, 1f, 1f, 0, 0, 1f)
        }
    }

    fun playMusic() {
        if (musicLoaded && exoPlayer?.isPlaying == false) {
            exoPlayer?.play()
        }
    }

    fun pauseMusic() {
        exoPlayer?.pause()
    }

    fun release() {
        soundPool?.release()
        soundPool = null
        exoPlayer?.release()
        exoPlayer = null
        sfxIdMap.clear()
        musicLoaded = false
    }
}
