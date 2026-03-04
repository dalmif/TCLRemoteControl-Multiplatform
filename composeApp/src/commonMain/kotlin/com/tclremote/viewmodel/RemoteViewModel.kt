package com.tclremote.viewmodel

import com.tclremote.data.TclSocketClient
import com.tclremote.data.CommandProvider
import com.tclremote.platform.ConnectionRepository
import com.tclremote.platform.getDeviceInfo
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RemoteViewModel(
    private val client: TclSocketClient,
    private val commands: CommandProvider,
    private val connectionRepository: ConnectionRepository,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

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
        val deviceInfo = getDeviceInfo()
        scope.launch {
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
            val result = client.connect(
                ip = ip,
                phoneName = deviceInfo.phoneName,
                uuid = deviceInfo.uuid
            )
            if (!result.isSuccess) {
                _isConnected.value = false
                _statusText.value = "Connect failed. Reconnecting..."
                scheduleReconnect()
            }
        }
    }

    private fun sendCommand(command: String) {
        scope.launch {
            client.send(command)
        }
    }

    // Volume
    fun volumeUp() = sendCommand(commands.volumeUp())
    fun volumeDown() = sendCommand(commands.volumeDown())
    fun mute() = sendCommand(commands.mute())

    // D-Pad
    fun dpadUp() = sendCommand(commands.dpadUp())
    fun dpadDown() = sendCommand(commands.dpadDown())
    fun dpadLeft() = sendCommand(commands.dpadLeft())
    fun dpadRight() = sendCommand(commands.dpadRight())
    fun dpadOk() = sendCommand(commands.dpadOk())

    // Control buttons
    fun power() = sendCommand(commands.power())
    fun home() = sendCommand(commands.home())
    fun back() = sendCommand(commands.back())
    fun input() = sendCommand(commands.input())
    fun settings() = sendCommand(commands.settings())

    // Channel
    fun channelUp() = sendCommand(commands.channelUp())
    fun channelDown() = sendCommand(commands.channelDown())

    // Media playback
    fun play() = sendCommand(commands.play())
    fun previous() = sendCommand(commands.previous())
    fun next() = sendCommand(commands.next())

    fun reconnectNow() {
        if (_isConnected.value) return // already connected
        connect()
    }

    fun disconnect() {
        reconnectJob?.cancel()
        scope.launch {
            client.disconnect()
        }
    }

    private fun scheduleReconnect() {
        if (currentIp.isBlank()) return
        if (reconnectJob?.isActive == true) return
        reconnectJob = scope.launch {
            var delayMs = 1_000L
            while (true) {
                delay(delayMs)
                if (currentIp.isBlank()) return@launch
                _statusText.value = "Reconnecting..."
                val deviceInfo = getDeviceInfo()
                val result = client.connect(
                    ip = currentIp,
                    phoneName = deviceInfo.phoneName,
                    uuid = deviceInfo.uuid
                )
                if (result.isSuccess) {
                    _statusText.value = "Connected"
                    _isConnected.value = true
                    return@launch
                }
                delayMs = (delayMs * 2).coerceAtMost(15_000L)
            }
        }
    }
}
