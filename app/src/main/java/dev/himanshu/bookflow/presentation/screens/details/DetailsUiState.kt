package dev.himanshu.bookflow.presentation.screens.details

import androidx.compose.runtime.Immutable

@Immutable
data class DetailsUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val bookDetailUiModel: BookDetailUiModel? = null
)
