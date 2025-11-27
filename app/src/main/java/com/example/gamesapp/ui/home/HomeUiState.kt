package com.example.gamesapp.ui.home

import com.example.gamesapp.data.model.Games

sealed class GamesUiState {
    data object Idle: GamesUiState()
    data class Success(val games: List<Games>) : GamesUiState()
    data object Error: GamesUiState()
}

data class HomeUiModel(
    val listGamesMostPopular: GamesUiState = GamesUiState.Idle,
    val listGamesTrending: GamesUiState = GamesUiState.Idle,
    val listGamesLastYear: GamesUiState = GamesUiState.Idle,
    val listGamesBattleRoyal: GamesUiState = GamesUiState.Idle,
    val listGamesPublisher: GamesUiState = GamesUiState.Idle
)