package dev.himanshu.bookflow.presentation.screens.favorite.components

import androidx.compose.runtime.Composable
import dev.himanshu.bookflow.presentation.screens.favorite.FavoriteBookUiModel

@Composable
fun FavoriteSuccessCase(
    favorites: List<FavoriteBookUiModel>,
    onClick: (String) -> Unit,
    onDelete: (String) -> Unit
) {
    if (favorites.isEmpty()) {
        NoFavoriteFound()
    } else {
        FavoriteList(favorites, onClick, onDelete)
    }
}