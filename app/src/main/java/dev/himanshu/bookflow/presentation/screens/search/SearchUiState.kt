package dev.himanshu.bookflow.presentation.screens.search

import androidx.compose.runtime.Immutable

@Immutable
data class SearchUiState(
    val isLoading: Boolean = false,
    val error: String = "",

    val query: String = "",

    val books: List<BookUiModel>? = null
)
