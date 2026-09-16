package com.pguillen.japanesen5.audio

import kotlin.js.ExperimentalWasmJsInterop
import kotlin.js.js

@OptIn(ExperimentalWasmJsInterop::class)
fun speakJapanese(text: String): Unit = js(
	"""
    {
        const synth = window.speechSynthesis;

        synth.cancel();

        const utterance = new SpeechSynthesisUtterance(text);
        utterance.lang = "ja-JP";
        utterance.rate = 0.9;

        const japaneseVoice = synth
            .getVoices()
            .find(voice => voice.lang.startsWith("ja"));

        if (japaneseVoice) {
            utterance.voice = japaneseVoice;
        }

        synth.speak(utterance);
    }
    """
)