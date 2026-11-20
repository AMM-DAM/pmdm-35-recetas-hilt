package com.pmdm.recetas.ui.features.receta

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.pmdm.recetas.ui.composables.buttonlike.ButtonLike

@Composable
fun CardReceta(
    recetaUiState: RecetaUiState,
    onLiked: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        modifier = modifier
    ) {
        Column {
            AsyncImage(
                model = recetaUiState.urlPhoto,
                contentDescription = recetaUiState.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(200.dp)
                    .clip(shape = CardDefaults.shape)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(8.dp)
            ) {
                Text(
                    recetaUiState.name,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(recetaUiState.description)

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(recetaUiState.chef)
                    ButtonLike(
                        liked = recetaUiState.liked,
                        likes = recetaUiState.likes,
                        onLiked = onLiked
                    )
                }
            }
        }
    }
}

@Composable
fun RecetaScreen(
    recetasUiStateList: List<RecetaUiState>,
    onRecetaEvent: (RecetaEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(
        0,
        0f,
        { recetasUiStateList.size }
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        HorizontalPager(
            state = pagerState,
        ) { i ->
            CardReceta(
                recetaUiState = recetasUiStateList[i],
                onLiked = { onRecetaEvent(RecetaEvent.OnLiked(i)) },
                modifier = Modifier.padding(20.dp)
            )
        }
        Row() {
            repeat(pagerState.pageCount) { i ->
                val color = if (pagerState.currentPage == i) Color.DarkGray else Color.LightGray
                Box(
                    modifier = Modifier
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(16.dp)
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun RecetaPreview() {
    val viewModel: RecetasViewModel = viewModel()
    RecetaScreen(
        viewModel.recetasUiState,
        viewModel::onRecetaEvent,
    )
}