package dev.himanshu.bookflow.presentation.screens.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import dev.himanshu.bookflow.coreUi.error.ErrorUi
import dev.himanshu.bookflow.coreUi.loader.Loader
import dev.himanshu.bookflow.presentation.screens.details.component.DetailSuccessCase

@Composable
fun DetailsScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {

    val viewModel = hiltViewModel<DetailsViewModel>()

    DetailsScreenContent(
        modifier = modifier,
        uiState = viewModel.uiState,
        onBackClick = onBackClick,
        onFavoriteToggle = viewModel::toggleFavorite,
    )

}

@Composable
private fun DetailsScreenContent(
    modifier: Modifier = Modifier,
    uiState: DetailsUiState,
    onBackClick: () -> Unit,
    onFavoriteToggle: (Boolean) -> Unit
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->

        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when {
                uiState.isLoading -> Loader.Simple()
                uiState.error.isNotEmpty() -> ErrorUi.Simple(message = uiState.error)
                uiState.bookDetailUiModel != null -> DetailSuccessCase(
                    bookDetailUiModel = uiState.bookDetailUiModel,
                    onBackClick = onBackClick,
                    onFavoriteToggle = onFavoriteToggle
                )

            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun DetailsScreenContentPreview(modifier: Modifier = Modifier) {
    DetailsScreenContent(
        modifier = modifier,
        uiState = DetailsUiState(
            isLoading = false,
            error = "",
            bookDetailUiModel = BookDetailUiModel.preview()
        ),
        onBackClick = {},
        onFavoriteToggle = {}
    )
}