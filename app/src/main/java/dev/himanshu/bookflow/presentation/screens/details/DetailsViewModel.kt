package dev.himanshu.bookflow.presentation.screens.details

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.himanshu.bookflow.domain.useCases.DeleteFavoriteUseCase
import dev.himanshu.bookflow.domain.useCases.GetBookDetailsUseCase
import dev.himanshu.bookflow.domain.useCases.InsertFavoriteUseCase
import dev.himanshu.bookflow.presentation.navigation.DetailNavGraph
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getBookDetailsUseCase: GetBookDetailsUseCase,
    private val deleteFavoriteUseCase: DeleteFavoriteUseCase,
    private val insertFavoriteUseCase: InsertFavoriteUseCase,
    savedStateHandle: SavedStateHandle
) :
    ViewModel() {

    var uiState by mutableStateOf(DetailsUiState())
        private set

    init {
        val id = savedStateHandle.toRoute<DetailNavGraph.Destination.Detail>().id
        id?.let {
            getBookDetails(id)
        }
    }

    fun toggleFavorite(bool: Boolean) = viewModelScope.launch {
        if (bool) {
            val previousState = uiState

            uiState = previousState.copy(
                bookDetailUiModel = previousState.bookDetailUiModel?.copy(isFavorite = false)
            )
            previousState.bookDetailUiModel?.let {
                deleteFavoriteUseCase.invoke(it.id)
            }

        } else {
            val previousUiState = uiState

            uiState = previousUiState.copy(
                bookDetailUiModel = previousUiState.bookDetailUiModel?.copy(
                    isFavorite = true
                )
            )
            val favBook = BookDetailUiModelToFavBookMapper.map(previousUiState.bookDetailUiModel!!)
            insertFavoriteUseCase.invoke(favBook)
        }
    }


    fun getBookDetails(id: String) = viewModelScope.launch {
        uiState = uiState.copy(isLoading = true)
        getBookDetailsUseCase.invoke(id)
            .onSuccess { data ->
                uiState = uiState.copy(
                    isLoading = false,
                    error = "",
                    bookDetailUiModel = BookDetailToBookDetailUiModel.map(data)
                )
            }.onFailure { error ->
                uiState = uiState.copy(
                    isLoading = false,
                    error = error.message.toString()
                )
            }
    }


}