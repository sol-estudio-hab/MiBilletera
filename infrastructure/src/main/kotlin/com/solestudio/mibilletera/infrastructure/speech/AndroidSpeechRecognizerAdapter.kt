package com.solestudio.mibilletera.infrastructure.speech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import com.solestudio.mibilletera.domain.common.DomainError
import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.port.SpeechToTextPort
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import javax.inject.Inject
import kotlin.coroutines.resume

/**
 * [SpeechToTextPort] backed by Android's on-device [SpeechRecognizer].
 * Chosen for the MVP because it requires no API key and works fully
 * on-device on most hardware. Swappable later (Whisper, cloud) since
 * callers only depend on the port.
 *
 * No audio is retained: [SpeechRecognizer] streams directly to a transcript
 * and this adapter never touches the raw PCM buffer, satisfying the spec's
 * data-minimization requirement.
 */
class AndroidSpeechRecognizerAdapter @Inject constructor(
    @ApplicationContext private val context: Context,
) : SpeechToTextPort {

    override suspend fun listenOnce(): Result<String> {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            return Result.Failure(DomainError.SpeechRecognitionFailed)
        }

        return suspendCancellableCoroutine { continuation ->
            val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale("es", "CO").toLanguageTag())
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            }

            recognizer.setRecognitionListener(
                object : RecognitionListener {
                    override fun onResults(results: Bundle) {
                        val transcript = results
                            .getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull()

                        if (transcript != null) {
                            continuation.resume(Result.Success(transcript))
                        } else {
                            continuation.resume(Result.Failure(DomainError.SpeechRecognitionFailed))
                        }
                        recognizer.destroy()
                    }

                    override fun onError(error: Int) {
                        val domainError = if (error == SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS) {
                            DomainError.SpeechRecognitionPermissionDenied
                        } else {
                            DomainError.SpeechRecognitionFailed
                        }
                        continuation.resume(Result.Failure(domainError))
                        recognizer.destroy()
                    }

                    override fun onReadyForSpeech(params: Bundle?) = Unit
                    override fun onBeginningOfSpeech() = Unit
                    override fun onRmsChanged(rmsdB: Float) = Unit
                    override fun onBufferReceived(buffer: ByteArray?) = Unit
                    override fun onEndOfSpeech() = Unit
                    override fun onPartialResults(partialResults: Bundle?) = Unit
                    override fun onEvent(eventType: Int, params: Bundle?) = Unit
                },
            )

            continuation.invokeOnCancellation { recognizer.destroy() }
            recognizer.startListening(intent)
        }
    }
}
