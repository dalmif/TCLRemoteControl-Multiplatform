package com.tclremote.data

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConnectionRepository @Inject constructor(
    private val prefs: Prefs
) {
    fun getLastIp(): String = prefs.getLastIp()

    fun saveLastIp(ip: String) {
        prefs.saveLastIp(ip)
    }
}
