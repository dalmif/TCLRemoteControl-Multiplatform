package com.tclremote.platform

import android.annotation.SuppressLint
import android.os.Build
import android.provider.Settings

@SuppressLint("HardwareIds")
actual fun getDeviceInfo(): DeviceInfoData {
    val context = getAndroidContext()
    val phoneName = Build.MODEL ?: "Android"
    val uuid = Settings.Secure.getString(
        context.contentResolver,
        Settings.Secure.ANDROID_ID
    ) ?: ""
    return DeviceInfoData(phoneName = phoneName, uuid = uuid)
}
