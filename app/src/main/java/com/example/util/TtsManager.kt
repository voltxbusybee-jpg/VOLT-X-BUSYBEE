package com.example.util

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import java.util.Locale

class TtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    var isInitialized = false
        private set

    var onSpeechStatusListener: ((utteranceId: String, isSpeaking: Boolean) -> Unit)? = null

    private var bizuVoice: Voice? = null
    private var voltVoice: Voice? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(Locale.US)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Log.w("TtsManager", "US English not supported for TTS")
                } else {
                    isInitialized = true
                    discoverDistinctVoices()
                    setupUtteranceListener()
                }
            } else {
                Log.e("TtsManager", "TTS initialization failed with code $status")
            }
        }
    }

    private fun discoverDistinctVoices() {
        try {
            val voices = tts?.voices
            if (!voices.isNullOrEmpty()) {
                val usVoices = voices.filter { it.locale == Locale.US || it.locale.language == "en" }
                // Look for feminine / softer sounding voice for Bizu
                bizuVoice = usVoices.firstOrNull { voice ->
                    val name = voice.name.lowercase()
                    (name.contains("female") || name.contains("sfg") || name.contains("women") || name.contains("soft")) && !voice.isNetworkConnectionRequired
                } ?: usVoices.firstOrNull { it.name.lowercase().contains("female") }

                // Look for masculine / deeper voice for Volt
                voltVoice = usVoices.firstOrNull { voice ->
                    val name = voice.name.lowercase()
                    (name.contains("male") || name.contains("tpc") || name.contains("iom") || name.contains("deep")) && !voice.isNetworkConnectionRequired
                } ?: usVoices.firstOrNull { it.name.lowercase().contains("male") }
            }
        } catch (e: Exception) {
            Log.w("TtsManager", "Voice discovery exception: ${e.message}")
        }
    }

    private fun setupUtteranceListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                utteranceId?.let { id ->
                    onSpeechStatusListener?.invoke(id, true)
                }
            }

            override fun onDone(utteranceId: String?) {
                utteranceId?.let { id ->
                    onSpeechStatusListener?.invoke(id, false)
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                utteranceId?.let { id ->
                    onSpeechStatusListener?.invoke(id, false)
                }
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                utteranceId?.let { id ->
                    onSpeechStatusListener?.invoke(id, false)
                }
            }
        })
    }

    var bizuSpeechRate: Float = 0.88f
    var voltSpeechRate: Float = 1.24f

    /**
     * Bizu Voice: Soft, compassionate, elevated pitch, calm mindful pacing
     */
    fun speakBizu(text: String, utteranceId: String = "bizu_tts") {
        if (!isInitialized) return
        stop()
        bizuVoice?.let { tts?.voice = it }
        tts?.setPitch(1.22f) // Softer, lighter, gentle pitch
        tts?.setSpeechRate(bizuSpeechRate) // Configurable pacing
        val params = Bundle()
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
    }

    /**
     * Volt Voice: Punchy, deep resonant tone, snappy upbeat pacing
     */
    fun speakVolt(text: String, utteranceId: String = "volt_tts") {
        if (!isInitialized) return
        stop()
        voltVoice?.let { tts?.voice = it }
        tts?.setPitch(0.86f) // Deeper, confident, chest resonance
        tts?.setSpeechRate(voltSpeechRate) // Configurable hyper-energetic pacing
        val params = Bundle()
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
    }

    /**
     * Duo Banter Voice: Dynamic balanced delivery
     */
    fun speakBanter(text: String, utteranceId: String = "banter_tts") {
        if (!isInitialized) return
        stop()
        tts?.setPitch(1.05f)
        tts?.setSpeechRate(1.10f)
        val params = Bundle()
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}

