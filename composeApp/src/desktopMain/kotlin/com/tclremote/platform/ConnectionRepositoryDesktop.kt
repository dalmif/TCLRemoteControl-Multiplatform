package com.tclremote.platform

import java.io.File

/**
 * Stores last IP in a file under Application Support so it works when the app
 * is run as a packaged .app (Java Preferences can fail in that environment).
 */
class ConnectionRepositoryDesktop : ConnectionRepository {

    private val prefsFile: File = run {
        val home = File(System.getProperty("user.home"))
        val appSupport = File(home, "Library/Application Support")
        val dir = File(appSupport, "TCL Remote")
        dir.mkdirs()
        File(dir, "prefs.txt")
    }

    override fun getLastIp(): String {
        if (!prefsFile.isFile()) return ""
        return try {
            prefsFile.readText().trim()
        } catch (_: Exception) {
            ""
        }
    }

    override fun saveLastIp(ip: String) {
        try {
            prefsFile.writeText(ip)
        } catch (_: Exception) { }
    }

}
