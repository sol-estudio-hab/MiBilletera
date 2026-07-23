package com.solestudio.mibilletera.core.common

import android.util.Log

/**
 * Thin logging facade. Centralizing logging here (instead of calling
 * android.util.Log directly from features) gives us one place to strip logs
 * in release builds and to enforce that sensitive data (audio, raw
 * transcripts, financial amounts) is never passed to [debug]/[error].
 */
object SafeLogger {
    fun debug(tag: String, message: String) {
        if (BuildConfigProvider.isDebug) {
            Log.d(tag, message)
        }
    }

    fun error(tag: String, message: String, throwable: Throwable? = null) {
        Log.e(tag, message, throwable)
    }
}

/**
 * Indirection over BuildConfig.DEBUG so this module doesn't need its own
 * generated BuildConfig just for one flag; the app module supplies it.
 */
object BuildConfigProvider {
    var isDebug: Boolean = false
}
