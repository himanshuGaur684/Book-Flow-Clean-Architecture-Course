package dev.himanshu.bookflow.presentation.screens.favorite

import androidx.compose.runtime.Immutable

@Immutable
data class FavoriteBookUiModel(
    val title: String,
    val id: String,
    val imageUrl: String
)
