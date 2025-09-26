package com.example.ejemplo6.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ejemplo6.AnimeViewModel
import com.example.ejemplo6.models.Anime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeListScreen(
    animeViewModel: AnimeViewModel,
    onAnimeClick: (Anime) -> Unit
) {
    var showFavorites by remember { mutableStateOf(false) }
    var isRefreshing by remember { mutableStateOf(false) }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { showFavorites = !showFavorites }) {
                Text(if (showFavorites) "Mostrar Todos" else "Mostrar Favoritos")
            }
            Button(onClick = {
                isRefreshing = true
                animeViewModel.loadAnimes()
                animeViewModel.loadFavorites()
                isRefreshing = false
            }) {
                Text("Refrescar")
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(8.dp)
        ) {
            val listToShow = if (showFavorites) {
                animeViewModel.animeList.filter { animeViewModel.isFavorite(it.id) }
            } else {
                animeViewModel.animeList
            }

            items(listToShow) { anime ->
                AnimeItem(
                    anime = anime,
                    isFavorite = animeViewModel.isFavorite(anime.id),
                    onFavoriteClick = { animeViewModel.toggleFavorite(anime.id) },
                    onItemClick = { onAnimeClick(anime) }
                )
            }
        }
    }
}

@Composable
fun AnimeItem(
    anime: Anime,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onItemClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clickable { onItemClick() }
    ) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = anime.title, style = MaterialTheme.typography.titleMedium)
                Text(text = anime.description, style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = { onFavoriteClick() }) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
