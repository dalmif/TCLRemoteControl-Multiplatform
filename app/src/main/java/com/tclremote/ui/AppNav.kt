package com.tclremote.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tclremote.ui.screens.ConnectScreen
import com.tclremote.ui.screens.RemoteScreen
import com.tclremote.viewmodel.AppViewModel
import com.tclremote.viewmodel.ConnectViewModel
import com.tclremote.viewmodel.RemoteViewModel

@Composable
fun AppNav() {
    val navController = rememberNavController()
    val appVm: AppViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = appVm.startDestination
    ) {
        composable("connect") {
            val vm: ConnectViewModel = hiltViewModel()
            ConnectScreen(
                initialIp = vm.initialIp,
                onConnect = { ip ->
                    vm.saveLastIp(ip)
                    navController.navigate("remote") {
                        popUpTo("connect") { inclusive = true }
                    }
                }
            )
        }
        composable("remote") {
            val vm: RemoteViewModel = hiltViewModel()

            LaunchedEffect(Unit) {
                vm.connect()
            }

            val isConnected by vm.isConnected.collectAsState()
            val statusText by vm.statusText.collectAsState()

            RemoteScreen(
                ip = vm.ip,
                isConnected = isConnected,
                statusText = statusText,
                onVolumeUp = { vm.volumeUp() },
                onVolumeDown = { vm.volumeDown() },
                onMute = { vm.mute() }
            )
        }
    }
}
