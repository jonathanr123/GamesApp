package com.example.gamesapp.ui.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.example.gamesapp.R
import com.example.gamesapp.data.model.Games
import com.example.gamesapp.theme.BlackBackground

val game = Games(id = 1, name = "Grand Theft Auto V", metacritic = 90, imageURL = "")

@Composable
fun CardGame(game: Games, width: Dp, height: Dp) {
    Card(
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = BlackBackground),
        modifier = Modifier
            .width(width)
            .height(height)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(8.dp),
                ambientColor = Color.Gray,
                spotColor = Color.Black
            ),
    ) {
        if (game.imageURL?.isBlank() == false) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(game.imageURL)
                    .memoryCachePolicy(CachePolicy.ENABLED)
                    .diskCachePolicy(CachePolicy.ENABLED)
                    .build(),
                contentScale = ContentScale.Crop,
                contentDescription = "Game image"
            )
        } else {
            Image(
                modifier = Modifier,
                painter = painterResource(id = R.drawable.gta),
                contentScale = ContentScale.Crop,
                contentDescription = "Game image"
            )
        }
    }
}

@Preview
@Composable
fun TopCardGamePreview() { TopCardGame(game, 0) }

@Composable
fun TopCardGame(game: Games, position: Int = 0) {
    Box(
        modifier = Modifier.padding(start = 35.dp)
    ) {
        NormalCardGame(game)
        Image(
            modifier = Modifier.size(100.dp).align(Alignment.BottomStart).absoluteOffset((-50).dp),
            painter = painterResource(
                id =
                    when (position) {
                        0 -> R.drawable.ic_number_one
                        1 -> R.drawable.ic_number_two
                        2 -> R.drawable.ic_number_three
                        3 -> R.drawable.ic_number_four
                        4 -> R.drawable.ic_number_five
                        5 -> R.drawable.ic_number_six
                        6 -> R.drawable.ic_number_seven
                        7 -> R.drawable.ic_number_eight
                        8 -> R.drawable.ic_number_nine
                        9 -> R.drawable.ic_number_ten
                        else -> R.drawable.ic_number_one
                    }
            ),
            contentDescription = "Game image"
        )
    }
}

@Preview
@Composable
fun SmallCardGamePreview() { SmallCardGame(game) }

@Composable
fun SmallCardGame(game: Games) = CardGame(game = game, width = 110.dp, height = 160.dp)

@Preview
@Composable
fun NormalCardGamePreview() { NormalCardGame(game) }

@Composable
fun NormalCardGame(game: Games) = CardGame(game = game, width = 180.dp, height = 250.dp)

@Preview
@Composable
fun LargeCardGamePreview() { LargeCardGame(game) }

@Composable
fun LargeCardGame(game: Games) = CardGame(game = game, width = 140.dp, height = 320.dp)

enum class CardGameType {
    TopCard,
    SmallCard,
    NormalCard,
    LargeCard
}
