package com.tclremote.viewmodel

import android.app.Application
import android.os.Build
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tclremote.data.ConnectionRepository
import com.tclremote.data.TclSocketClient
import com.tclremote.data.VolumeCommandProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class RemoteViewModel @Inject constructor(
    private val app: Application,
    private val client: TclSocketClient,
    private val commands: VolumeCommandProvider,
    private val connectionRepository: ConnectionRepository,
) : ViewModel() {
    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected

    private val _statusText = MutableStateFlow("Idle")
    val statusText: StateFlow<String> = _statusText

    val ip: String
        get() = connectionRepository.getLastIp()

    private var currentIp: String = ""
    private var reconnectJob: Job? = null

    fun connect() {
        currentIp = connectionRepository.getLastIp()
        if (currentIp.isBlank()) return
        val ip = currentIp
        reconnectJob?.cancel()
        val name = Build.MODEL ?: "Android"
        val uuid = TclSocketClient.getAndroidId(app)
        viewModelScope.launch {
            client.setListener(object : TclSocketClient.Listener {
                override fun onConnected() {
                    _isConnected.value = true
                    _statusText.value = "Connected"
                }

                override fun onDisconnected(reason: String) {
                    _isConnected.value = false
                    _statusText.value = "Disconnected: $reason. Reconnecting..."
                    scheduleReconnect()
                }
            })

            _statusText.value = "Connecting..."
            val result = client.connect(ip = ip, phoneName = name, uuid = uuid)
            if (!result.isSuccess) {
                _isConnected.value = false
                _statusText.value = "Connect failed. Reconnecting..."
                scheduleReconnect()
            }
        }
    }

    fun volumeUp() {
        viewModelScope.launch {
            client.send(commands.volumeUp())
        }
    }

    fun volumeDown() {
        viewModelScope.launch {
            client.send(commands.volumeDown())
        }
    }

    fun mute() {
        viewModelScope.launch {
            client.send(commands.mute())
        }
    }

    private fun scheduleReconnect() {
        if (currentIp.isBlank()) return
        if (reconnectJob?.isActive == true) return
        reconnectJob = viewModelScope.launch {
            var delayMs = 1_000L
            while (true) {
                delay(delayMs)
                if (currentIp.isBlank()) return@launch
                _statusText.value = "Reconnecting..."
                val name = Build.MODEL ?: "Android"
                val uuid = TclSocketClient.getAndroidId(app)
                val result = client.connect(ip = currentIp, phoneName = name, uuid = uuid)
                if (result.isSuccess) {
                    _statusText.value = "Connected"
                    _isConnected.value = true
                    return@launch
                }
                delayMs = (delayMs * 2).coerceAtMost(15_000L)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        reconnectJob?.cancel()
        viewModelScope.launch {
            client.disconnect()
        }
    }
}
