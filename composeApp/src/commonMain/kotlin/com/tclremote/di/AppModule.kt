package com.tclremote.di

import com.tclremote.data.TclSocketClient
import com.tclremote.data.CommandProvider
import com.tclremote.viewmodel.AppViewModel
import com.tclremote.viewmodel.ConnectViewModel
import com.tclremote.viewmodel.RemoteViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val appModule = module {
    singleOf(::CommandProvider)
    single { TclSocketClient() }
    single { AppViewModel(get()) }
    single { ConnectViewModel(get()) }
    single { RemoteViewModel(get(), get(), get()) }
}
