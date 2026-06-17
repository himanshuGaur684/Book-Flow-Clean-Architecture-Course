package dev.himanshu.bookflow.presentation.screens.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import dev.himanshu.bookflow.coreUi.appBars.AppBars
import dev.himanshu.bookflow.coreUi.error.ErrorUi
import dev.himanshu.bookflow.coreUi.loader.Loader
import dev.himanshu.bookflow.presentation.screens.search.components.SearchField
import dev.himanshu.bookflow.presentation.screens.search.components.SuccessSearchCase

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit,
    onFloatingActionClick: () -> Unit

) {

    val viewModel = hiltViewModel<SearchViewModel>()

    SearchScreenContent(
        modifier = modifier.fillMaxSize(),
        uiState = viewModel.uiState,
        onQueryChange = viewModel::onQueryChange,
        onClick = onClick,
        onFloatingActionClick = onFloatingActionClick
    )

}

@Composable
private fun SearchScreenContent(
    modifier: Modifier = Modifier,
    uiState: SearchUiState,
    onQueryChange: (String) -> Unit,
    onClick: (String) -> Unit,
    onFloatingActionClick: () -> Unit
) {

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = onFloatingActionClick) {
                Icon(imageVector = Icons.Default.Favorite, contentDescription = null)
            }
        }) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize()) {

            AppBars.IconWithCenter(
                modifier = Modifier.fillMaxWidth(),
                title = "Book Flow",
                icon = Icons.Default.Book
            )


            Spacer(modifier = Modifier.height(12.dp))

            SearchField(
                modifier = Modifier,
                query = uiState.query,
                onQueryChange = onQueryChange
            )


            when {
                uiState.isLoading -> Loader.Simple()

                uiState.error.isNotEmpty() -> ErrorUi.Simple(
                    modifier = Modifier.fillMaxSize(),
                    message = uiState.error
                )

                uiState.books != null -> SuccessSearchCase(uiState.books, onClick)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun SearchScreenContentPreview(modifier: Modifier = Modifier) {
    SearchScreenContent(
        modifier = modifier,
        uiState = SearchUiState(
            isLoading = false,
            error = "",
            query = "Harry",
            books = BookUiModel.previewBookUIModels()
        ),
        onQueryChange = {},
        onClick = { },
        onFloatingActionClick = {},
    )
}

@Preview(showBackground = true)
@Composable
fun SearchScreenContentPreviewLoading(modifier: Modifier = Modifier) {
    SearchScreenContent(
        modifier = modifier,
        uiState = SearchUiState(
            isLoading = true,
            error = "",
            query = "Harry",
            books = null
        ),
        onQueryChange = {},
        onClick = { },
        onFloatingActionClick = {},
    )
}

@Preview(showBackground = true)
@Composable
fun SearchScreenContentPreviewError(modifier: Modifier = Modifier) {
    SearchScreenContent(
        modifier = modifier,
        uiState = SearchUiState(
            isLoading = false,
            error = "Something went wrong",
            query = "Harry",
            books = null
        ),
        onQueryChange = {},
        onClick = { },
        onFloatingActionClick = {},
    )
}