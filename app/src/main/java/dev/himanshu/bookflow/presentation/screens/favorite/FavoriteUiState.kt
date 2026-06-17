package dev.himanshu.bookflow.presentation.screens.favorite

import androidx.compose.runtime.Immutable

@Immutable
data class FavoriteUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val favorites: List<FavoriteBookUiModel>? = null
)
