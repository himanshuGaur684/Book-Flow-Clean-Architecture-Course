package dev.himanshu.bookflow.presentation.screens.favorite.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.himanshu.bookflow.presentation.screens.favorite.FavoriteBookUiModel

@Composable
fun FavoriteList(
    favorites: List<FavoriteBookUiModel>,
    onClick: (String) -> Unit,
    onDelete: (String) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(favorites) { item ->

            FavoriteBookItemUi(onClick, item, onDelete)

        }
    }
}