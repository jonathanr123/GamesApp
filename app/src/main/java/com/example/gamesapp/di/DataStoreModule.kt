package com.example.gamesapp.di

import com.example.gamesapp.core.DataStoreManager
import org.koin.dsl.module

val dataStoreModule = module {
    single<DataStoreManager> { DataStoreManager(get()) }
}