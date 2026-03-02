package com.tclremote.platform

import android.content.Context

private var androidContext: Context? = null

fun setAndroidContext(context: Context) {
    androidContext = context.applicationContext
}

internal fun getAndroidContext(): Context {
    return androidContext ?: throw IllegalStateException("Android context not initialized")
}
