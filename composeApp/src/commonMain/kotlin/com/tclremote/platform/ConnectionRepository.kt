package com.tclremote.platform

interface ConnectionRepository {
    fun getLastIp(): String
    fun saveLastIp(ip: String)
}
