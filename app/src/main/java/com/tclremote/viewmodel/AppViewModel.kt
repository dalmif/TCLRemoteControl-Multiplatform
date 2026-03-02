package com.tclremote.viewmodel

import androidx.lifecycle.ViewModel
import com.tclremote.data.ConnectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AppViewModel @Inject constructor(
    private val connectionRepository: ConnectionRepository
) : ViewModel() {

    val startDestination: String
        get() = if (connectionRepository.getLastIp().isNotBlank()) "remote" else "connect"
}
