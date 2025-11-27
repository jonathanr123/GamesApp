package com.example.gamesapp.di

import com.example.gamesapp.data.repository.RawgRepository
import com.example.gamesapp.ui.home.HomeV2ViewModel
import com.example.gamesapp.ui.viewmodel.FavoritesViewModel
import com.example.gamesapp.ui.viewmodel.GameDetailViewModel
import com.example.gamesapp.ui.viewmodel.HomeViewModel
import com.example.gamesapp.ui.viewmodel.SearchViewModel
import com.example.gamesapp.ui.viewmodel.VideosViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<RawgRepository> { RawgRepository(get(), get()) }

    viewModel { HomeV2ViewModel(get(), get()) }
    viewModel { HomeViewModel(get(), get()) }
    viewModel { SearchViewModel(get()) }
    viewModel { VideosViewModel(get()) }
    viewModel { FavoritesViewModel(get()) }
    viewModel { GameDetailViewModel(get()) }
}