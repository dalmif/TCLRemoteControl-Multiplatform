package com.tclremote.di

import android.content.Context
import com.tclremote.data.Prefs
import com.tclremote.data.TclSocketClient
import com.tclremote.data.VolumeCommandProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePrefs(@ApplicationContext context: Context): Prefs {
        return Prefs(context)
    }

    @Provides
    @Singleton
    fun provideTclSocketClient(): TclSocketClient {
        return TclSocketClient()
    }

    @Provides
    @Singleton
    fun provideVolumeCommandProvider(): VolumeCommandProvider {
        return VolumeCommandProvider()
    }
}
