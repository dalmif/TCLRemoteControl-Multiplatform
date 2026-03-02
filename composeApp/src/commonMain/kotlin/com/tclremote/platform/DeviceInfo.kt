package com.tclremote.platform

expect fun getDeviceInfo(): DeviceInfoData

data class DeviceInfoData(
    val phoneName: String,
    val uuid: String
)
