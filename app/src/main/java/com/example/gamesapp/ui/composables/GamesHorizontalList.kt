package com.example.gamesapp.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamesapp.data.model.Games
import com.example.gamesapp.theme.White

val listNewGames = listOf<Games>(
    Games(
        id = 1,
        name = "Grand Theft Auto V",
        metacritic = 90,
    ),
    Games(
        id = 2,
        name = "Grand Theft Auto 6",
        metacritic = 90,
    ),
    Games(
        id = 3,
        name = "Grand Theft Auto 7",
        metacritic = 90,
    ),
    Games(
        id = 4,
        name = "Grand Theft Auto 8",
        metacritic = 90,
    )
)

@Preview
@Composable
fun GamesHorizontalListPreview() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item { GamesHorizontalList(titleSection = "Most Popular", listGames = listNewGames, cardGameType = CardGameType.TopCard) }
        item { GamesHorizontalList(listGames = listNewGames, cardGameType = CardGameType.SmallCard) }
        item { GamesHorizontalList(listGames = listNewGames, cardGameType = CardGameType.NormalCard) }
        item { GamesHorizontalList(listGames = listNewGames, cardGameType = CardGameType.LargeCard) }
    }
}

@Composable
fun GamesHorizontalList(titleSection: String = "", listGames: List<Games>, cardGameType: CardGameType) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        if (titleSection.isNotBlank()) {
            Text(
                modifier = Modifier.padding(bottom = 8.dp),
                text = titleSection,
                color = White,
                fontSize = 25.sp,
            )
        }
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items =
                    when (cardGameType) {
                        CardGameType.TopCard -> listGames.take(10)
                        else -> listGames
                    },
                key = { it.id ?: 0 }
            ) { game ->
                when (cardGameType) {
                    CardGameType.TopCard -> TopCardGame(game, listGames.indexOf(game))
                    CardGameType.SmallCard -> SmallCardGame(game)
                    CardGameType.NormalCard -> NormalCardGame(game)
                    CardGameType.LargeCard -> LargeCardGame(game)
                }
            }
        }
    }
}
