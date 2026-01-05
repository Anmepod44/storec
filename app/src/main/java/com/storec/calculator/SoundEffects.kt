package com.storec.calculator

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext

class SoundEffectManager(context: Context) {
    private val soundPool: SoundPool = SoundPool.Builder()
        .setMaxStreams(5)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        )
        .build()

    // In a real app, you'd load actual sound files from res/raw
    // For now, we'll use system sounds via haptic feedback
    fun playButtonSound() {
        // This would play a custom sound effect
        // soundPool.play(buttonSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun playOperationSound() {
        // This would play an operation sound
        // soundPool.play(operationSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun playCalculateSound() {
        // This would play a calculation complete sound
        // soundPool.play(calculateSoundId, 1f, 1f, 1, 0, 1f)
    }

    fun release() {
        soundPool.release()
    }
}

@Composable
fun rememberSoundEffectManager(): SoundEffectManager {
    val context = LocalContext.current
    return remember { SoundEffectManager(context) }
}