package com.example.gamesapp.application

import android.app.Application
import com.example.gamesapp.di.appModule
import com.example.gamesapp.di.dataStoreModule
import com.example.gamesapp.di.networkModule
import com.example.gamesapp.di.roomModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class GamesApp: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@GamesApp)
            modules(
                listOf(
                    roomModule,
                    networkModule,
                    dataStoreModule,
                    appModule
                )
            )
        }
    }

}