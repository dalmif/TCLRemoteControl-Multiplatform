package com.tclremote.viewmodel

import com.tclremote.platform.ConnectionRepository

class AppViewModel(
    private val connectionRepository: ConnectionRepository
) {
    val startDestination: String
        get() = if (connectionRepository.getLastIp().isNotBlank()) "remote" else "connect"
}
