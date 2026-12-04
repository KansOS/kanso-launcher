package eu.kanso.launcher

import android.util.Log

// Never sensitive information in logs.
object Logger {

    private const val TAG = "KansOS"

    fun info(message: String) {
        Log.i(TAG, message)
    }

    fun error(
        message: String,
        throwable: Throwable? = null
    ) {
        Log.e(TAG, message, throwable)
    }

    fun debug(message: String) {
        Log.d(TAG, message)
    }

    fun warn(message: String) {
        Log.w(TAG, message)
    }

    fun verbose(message: String) {
        Log.v(TAG, message)
    }

    fun assert(
        condition: Boolean,
        message: String
    ) {
        if (!condition) {
            Log.wtf(TAG, message)
        }
    }

    fun success(message: String) {
        Log.i(TAG, "OK: $message")
    }
}
