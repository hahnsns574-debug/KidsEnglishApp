package com.example.kidsenglish.audio

import android.media.AudioManager
import android.media.ToneGenerator

class SoundEffectManager {
    private var toneGenerator: ToneGenerator? = try {
        ToneGenerator(AudioManager.STREAM_MUSIC, 80)
    } catch (_: Exception) {
        null
    }

    fun playCorrect() {
        toneGenerator?.startTone(ToneGenerator.TONE_PROP_ACK, 160)
    }

    fun playWrong() {
        toneGenerator?.startTone(ToneGenerator.TONE_PROP_NACK, 200)
    }

    fun playVictory() {
        toneGenerator?.startTone(ToneGenerator.TONE_PROP_BEEP2, 300)
    }

    fun release() {
        toneGenerator?.release()
        toneGenerator = null
    }
}
