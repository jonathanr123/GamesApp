package com.example.gamesapp.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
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

@Preview
@Composable
fun GamesZoomHorizontalListPreview() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item { GamesZoomHorizontalList(titleSection = "Most Popular", listGames = listNewGames, cardGameType = CardGameType.TopCard) }
        item { GamesZoomHorizontalList(listGames = listNewGames, cardGameType = CardGameType.SmallCard) }
        item { GamesZoomHorizontalList(listGames = listNewGames, cardGameType = CardGameType.NormalCard) }
        item { GamesZoomHorizontalList(listGames = listNewGames, cardGameType = CardGameType.LargeCard) }
    }
}

@Composable
fun GamesZoomHorizontalList(titleSection: String = "", listGames: List<Games>, cardGameType: CardGameType) {

    val listState = rememberLazyListState()
    var viewportWidth by remember { mutableFloatStateOf(0f) }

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
            state = listState,
            modifier = Modifier.fillMaxWidth()
                .onGloballyPositioned { coordinates ->
                    viewportWidth = coordinates.size.width.toFloat()
                },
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
                val midpoint = viewportWidth / 2f
                val itemInfo = listState.layoutInfo.visibleItemsInfo
                    .firstOrNull { it.key == (game.id ?: 0) }

                val scale = if (itemInfo != null && viewportWidth > 0f) {

                    val itemMidpoint = itemInfo.offset + itemInfo.size / 2f
                    val distanceFromCenter = kotlin.math.abs(midpoint - itemMidpoint)

                    val shrinkAmount = 0.10f
                    val shrinkDistance = midpoint * 0.90f

                    val s0 = 1.05f
                    val s1 = 1f - shrinkAmount

                    val clamped = minOf(shrinkDistance, distanceFromCenter)

                    s0 + (s1 - s0) * (clamped / shrinkDistance)

                } else 1f
                Box(
                    modifier = Modifier.graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                    }
                ) {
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
}
