package com.example.gamesapp.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.gamesapp.R
import com.example.gamesapp.theme.BlackBackground
import com.example.gamesapp.ui.composables.CardGameType
import com.example.gamesapp.ui.composables.GamesHorizontalList
import com.example.gamesapp.ui.composables.listNewGames
import com.example.gamesapp.ui.view.BottomNavigationBar
import com.example.gamesapp.ui.viewmodel.HomeViewModel

@Composable
fun HomeScreen(navController: NavHostController, viewModel: HomeV2ViewModel) {
    HomeView(
        homeUiModel = viewModel.homeUiState.value
    )
}

@Preview
@Composable
fun HomeScreenPreview() {
    val navController = rememberNavController()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            HomeView(
                HomeUiModel(
                    listGamesMostPopular = GamesUiState.Success(listNewGames),
                    listGamesTrending = GamesUiState.Success(listNewGames),
                    listGamesLastYear = GamesUiState.Success(listNewGames),
                    listGamesBattleRoyal = GamesUiState.Success(listNewGames),
                    listGamesPublisher = GamesUiState.Success(listNewGames)
                )
            )
        }

    }
}

@Composable
fun HomeView(
    homeUiModel: HomeUiModel
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(color = BlackBackground),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        when (homeUiModel.listGamesMostPopular) {
            is GamesUiState.Success -> {
                item {
                    GamesHorizontalList(
                        titleSection = stringResource(R.string.tv_title_section_games),
                        listGames = homeUiModel.listGamesMostPopular.games,
                        cardGameType = CardGameType.TopCard
                    )
                    Spacer(modifier = Modifier.height(15.dp))
                }
            }

            else -> {}
        }

        when (homeUiModel.listGamesTrending) {
            is GamesUiState.Success -> {
                item {
                    GamesHorizontalList(
                        titleSection = stringResource(R.string.tv_title_section_trending),
                        listGames = homeUiModel.listGamesTrending.games,
                        cardGameType = CardGameType.LargeCard
                    )
                    Spacer(modifier = Modifier.height(15.dp))
                }
            }

            else -> {}
        }

        when (homeUiModel.listGamesLastYear) {
            is GamesUiState.Success -> {
                item {
                    GamesHorizontalList(
                        titleSection = stringResource(R.string.tv_title_section_last_year),
                        listGames = homeUiModel.listGamesLastYear.games,
                        cardGameType = CardGameType.SmallCard
                    )
                    Spacer(modifier = Modifier.height(15.dp))
                }
            }

            else -> {}
        }

        when (homeUiModel.listGamesBattleRoyal) {
            is GamesUiState.Success -> {
                item {
                    GamesHorizontalList(
                        titleSection = stringResource(R.string.tv_title_section_battle_royale),
                        listGames = homeUiModel.listGamesBattleRoyal.games,
                        cardGameType = CardGameType.SmallCard
                    )
                    Spacer(modifier = Modifier.height(15.dp))
                }
            }

            else -> {}
        }

        when (homeUiModel.listGamesPublisher) {
            is GamesUiState.Success -> {
                item {
                    GamesHorizontalList(
                        titleSection = stringResource(R.string.tv_title_section_by_ubisoft),
                        listGames = homeUiModel.listGamesPublisher.games,
                        cardGameType = CardGameType.SmallCard
                    )
                    Spacer(modifier = Modifier.height(15.dp))
                }
            }

            else -> {}
        }
    }
}