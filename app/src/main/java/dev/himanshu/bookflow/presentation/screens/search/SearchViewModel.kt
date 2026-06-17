package dev.himanshu.bookflow.presentation.screens.search

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.himanshu.bookflow.domain.useCases.SearchBooksUseCase
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchBooksUseCase: SearchBooksUseCase
) : ViewModel() {

    var uiState by mutableStateOf(SearchUiState())
        private set

    private val query: MutableStateFlow<String> = MutableStateFlow("")

    init {
        query.debounce(500)
            .filter { it.isNotEmpty() }
            .onEach {
                searchBooks(it)
            }.launchIn(viewModelScope)
    }

    fun onQueryChange(newQuery: String) {
        uiState = uiState.copy(query = newQuery)
        query.update { newQuery }
    }

    fun searchBooks(query: String) = viewModelScope.launch {
        uiState = uiState.copy(isLoading = true)
        searchBooksUseCase.invoke(query)
            .onSuccess { data ->
                uiState = uiState.copy(
                    isLoading = false,
                    error = "",
                    books = BookToBookUiModel.map(data)
                )
            }.onFailure { error ->
                uiState = uiState.copy(
                    isLoading = false,
                    error = error.message.toString(),
                )
            }
    }


}