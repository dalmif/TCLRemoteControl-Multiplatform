package com.tclremote

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tclremote.platform.ConnectionRepositoryImpl
import com.tclremote.platform.setAndroidContext
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.dsl.module

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setAndroidContext(this)

        startKoin {
            androidLogger()
            androidContext(this@MainActivity)
            modules(
                com.tclremote.di.appModule,
                module {
                    single<com.tclremote.platform.ConnectionRepository> {
                        val ctx = com.tclremote.platform.getAndroidContext()
                        val prefs = ctx.getSharedPreferences("tclremote", Context.MODE_PRIVATE)
                        ConnectionRepositoryImpl(prefs)
                    }
                }
            )
        }

        setContent {
            App()
        }
    }
}
