package com.example.gamesapp.di

import androidx.room.Room
import com.example.gamesapp.data.database.GamesDB
import org.koin.dsl.module

private const val DATABASE_NAME = "games_db"

val roomModule = module {

    single<GamesDB> {
        Room.databaseBuilder(
            get(),
            GamesDB::class.java,
            DATABASE_NAME
        ).build()
    }

    single { get<GamesDB>().gamesDao }
}