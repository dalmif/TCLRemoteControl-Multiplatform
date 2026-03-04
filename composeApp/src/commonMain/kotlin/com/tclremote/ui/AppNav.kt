package com.tclremote.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.tclremote.ui.screens.ConnectScreen
import com.tclremote.ui.screens.RemoteScreen
import com.tclremote.viewmodel.AppViewModel
import com.tclremote.viewmodel.ConnectViewModel
import com.tclremote.viewmodel.RemoteViewModel
import org.koin.compose.koinInject

@Composable
fun AppNav() {
    val appVm: AppViewModel = koinInject()
    var currentScreen by remember { mutableStateOf(appVm.startDestination) }

    when (currentScreen) {
        "connect" -> {
            val vm: ConnectViewModel = koinInject()
            ConnectScreen(
                initialIp = vm.initialIp,
                onConnect = { ip ->
                    vm.saveLastIp(ip)
                    currentScreen = "remote"
                }
            )
        }
        "remote" -> {
            val vm: RemoteViewModel = koinInject()
            LaunchedEffect(Unit) {
                vm.connect()
            }
            val isConnected by vm.isConnected.collectAsState()
            val statusText by vm.statusText.collectAsState()

            RemoteScreen(
                ip = vm.ip,
                isConnected = isConnected,
                statusText = statusText,
                onIpClick = {
                    vm.disconnect()
                    currentScreen = "connect"
                },
                onPower = { vm.power() },
                onInput = { vm.input() },
                onSettings = { vm.settings() },
                onDpadUp = { vm.dpadUp() },
                onDpadDown = { vm.dpadDown() },
                onDpadLeft = { vm.dpadLeft() },
                onDpadRight = { vm.dpadRight() },
                onDpadOk = { vm.dpadOk() },
                onBack = { vm.back() },
                onHome = { vm.home() },
                onMute = { vm.mute() },
                onVolumeUp = { vm.volumeUp() },
                onVolumeDown = { vm.volumeDown() },
                onChannelUp = { vm.channelUp() },
                onChannelDown = { vm.channelDown() },
                onPrevious = { vm.previous() },
                onPlay = { vm.play() },
                onNext = { vm.next() },
            )
        }
    }
}
