package com.solestudio.mibilletera.domain.port

import com.solestudio.mibilletera.domain.common.Result

/**
 * Abstracts the audio-to-text engine so the provider (Android
 * SpeechRecognizer, Whisper, cloud APIs, ...) can be swapped without
 * touching use cases. The current adapter is
 * `infrastructure/speech/AndroidSpeechRecognizerAdapter`.
 */
interface SpeechToTextPort {
    /**
     * Starts listening and suspends until a final transcript (or error) is
     * produced. Implementations must not retain the raw audio once the
     * transcript is returned (data minimization).
     */
    suspend fun listenOnce(): Result<String>
}
