package com.tclremote.platform

import java.net.InetAddress
import java.util.UUID

actual fun getDeviceInfo(): DeviceInfoData {
    val phoneName = try {
        InetAddress.getLocalHost().hostName ?: "Mac"
    } catch (_: Exception) {
        "Mac"
    }
    val uuid = UUID.randomUUID().toString()
    return DeviceInfoData(phoneName = phoneName, uuid = uuid)
}
