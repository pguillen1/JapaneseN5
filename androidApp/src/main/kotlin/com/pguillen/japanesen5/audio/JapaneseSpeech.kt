package com.pguillen.japanesen5.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import java.util.Locale

/** Android equivalent of the Web Speech API used by the Web app. */
class JapaneseSpeech(context: Context) : TextToSpeech.OnInitListener {
    private val textToSpeech = TextToSpeech(context.applicationContext, this)
    private var isReady = false

    override fun onInit(status: Int) {
        if (status != TextToSpeech.SUCCESS) return

        textToSpeech.language = Locale.JAPAN
        textToSpeech.setSpeechRate(0.9f)
        textToSpeech.voice = textToSpeech.voices
            ?.firstOrNull { voice: Voice -> voice.locale.language == Locale.JAPANESE.language }
        isReady = true
    }

    fun speak(text: String) {
        if (!isReady || text.isBlank()) return

        textToSpeech.speak(
            text,
            TextToSpeech.QUEUE_FLUSH,
            null,
            "japanese-vocabulary",
        )
    }

    fun shutdown() {
        textToSpeech.stop()
        textToSpeech.shutdown()
        isReady = false
    }
}
