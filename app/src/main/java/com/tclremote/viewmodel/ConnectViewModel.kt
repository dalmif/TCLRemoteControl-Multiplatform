package com.tclremote.viewmodel

import androidx.lifecycle.ViewModel
import com.tclremote.data.ConnectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ConnectViewModel @Inject constructor(
    private val connectionRepository: ConnectionRepository
) : ViewModel() {

    val initialIp: String
        get() = connectionRepository.getLastIp()

    fun saveLastIp(ip: String) {
        connectionRepository.saveLastIp(ip)
    }
}
