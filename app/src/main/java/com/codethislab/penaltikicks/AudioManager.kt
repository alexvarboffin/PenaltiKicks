package com.codethislab.penaltikicks

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

class AudioManager private constructor() {
    private lateinit var context: Context
    private lateinit var soundPlayer: ExoPlayer
    private lateinit var musicPlayer: ExoPlayer
    
    fun initialize(context: Context) {
        this.context = context
        soundPlayer = ExoPlayer.Builder(context).build()
        musicPlayer = ExoPlayer.Builder(context).build()
    }
    
    fun playSound(soundResourceId: Int) {
        val soundUri = "rawresource:///" + soundResourceId
        val mediaItem = MediaItem.fromUri(soundUri)
        soundPlayer.setMediaItem(mediaItem)
        soundPlayer.prepare()
        soundPlayer.play()
    }
    
    fun playMusic(musicResourceId: Int) {
        val musicUri = "rawresource:///" + musicResourceId
        val mediaItem = MediaItem.fromUri(musicUri)
        musicPlayer.setMediaItem(mediaItem)
        musicPlayer.prepare()
        musicPlayer.play()
        musicPlayer.repeatMode = ExoPlayer.REPEAT_MODE_ALL
    }
    
    fun setVolume(volume: Float) {
        soundPlayer.volume = volume
        musicPlayer.volume = volume
    }
    
    fun mute() {
        soundPlayer.volume = 0f
        musicPlayer.volume = 0f
    }
    
    fun unmute() {
        soundPlayer.volume = 1f
        musicPlayer.volume = 1f
    }
    
    fun release() {
        soundPlayer.release()
        musicPlayer.release()
    }
    
    companion object {
        @Volatile
        private var INSTANCE: AudioManager? = null
        
        fun getInstance(): AudioManager {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: AudioManager().also { INSTANCE = it }
            }
        }
    }
}