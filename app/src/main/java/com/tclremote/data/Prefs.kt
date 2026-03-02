package com.tclremote.data

import android.content.Context

class Prefs(context: Context) {
    private val prefs = context.getSharedPreferences("tclremote", Context.MODE_PRIVATE)

    fun saveLastIp(ip: String) {
        prefs.edit().putString(KEY_LAST_IP, ip).apply()
    }

    fun getLastIp(): String {
        return prefs.getString(KEY_LAST_IP, "") ?: ""
    }

    companion object {
        private const val KEY_LAST_IP = "last_ip"
    }
}
