package com.tclremote.platform

import android.content.Context
import android.content.SharedPreferences

class ConnectionRepositoryImpl(
    private val prefs: SharedPreferences
) : ConnectionRepository {

    override fun getLastIp(): String {
        return prefs.getString(KEY_LAST_IP, "") ?: ""
    }

    override fun saveLastIp(ip: String) {
        prefs.edit().putString(KEY_LAST_IP, ip).apply()
    }

    companion object {
        private const val KEY_LAST_IP = "last_ip"
    }
}
