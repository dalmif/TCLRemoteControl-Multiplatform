package com.tclremote.viewmodel

import com.tclremote.platform.ConnectionRepository

class ConnectViewModel(
    private val connectionRepository: ConnectionRepository
) {
    val initialIp: String
        get() = connectionRepository.getLastIp()

    fun saveLastIp(ip: String) {
        connectionRepository.saveLastIp(ip)
    }
}
