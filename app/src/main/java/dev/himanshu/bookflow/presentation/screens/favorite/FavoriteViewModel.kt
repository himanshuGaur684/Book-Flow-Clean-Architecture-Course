package dev.himanshu.bookflow.presentation.screens.favorite

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.himanshu.bookflow.domain.useCases.DeleteFavoriteUseCase
import dev.himanshu.bookflow.domain.useCases.GetAllFavoritesUseCase
import jakarta.inject.Inject
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val getAllFavoritesUseCase: GetAllFavoritesUseCase,
    private val deleteFavoriteUseCase: DeleteFavoriteUseCase
) : ViewModel() {

    var uiState by mutableStateOf(FavoriteUiState())
        private set

    init {
        getAllFavoritesUseCase()
            .onStart { uiState = uiState.copy(isLoading = true) }
            .map { favoritesBooks ->
                favoritesBooks.map { favBook ->
                    FavBookToFavoriteBookUiModelMapper.map(favBook)
                }
            }.onEach { list ->
                uiState = uiState.copy(
                    isLoading = false,
                    error = "",
                    favorites = list
                )
            }.catch { uiState = uiState.copy(isLoading = false, error = it.message.toString()) }
            .launchIn(viewModelScope)
    }


    fun onDelete(id: String) = viewModelScope.launch {
        deleteFavoriteUseCase.invoke(id)
    }


}