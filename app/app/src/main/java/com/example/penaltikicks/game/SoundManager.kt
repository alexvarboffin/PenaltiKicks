package com.example.penaltikicks.game

import android.content.Context
import android.media.MediaPlayer

object SoundManager {
    private val soundMap = mutableMapOf<Int, MediaPlayer>()

    fun loadSounds(context: Context, sounds: List<Int>) {
        sounds.forEach { soundId ->
            if (!soundMap.containsKey(soundId)) {
                soundMap[soundId] = MediaPlayer.create(context, soundId)
            }
        }
    }

    fun playSound(soundId: Int) {
        soundMap[soundId]?.start()
    }

    fun release() {
        soundMap.values.forEach { it.release() }
        soundMap.clear()
    }
}
