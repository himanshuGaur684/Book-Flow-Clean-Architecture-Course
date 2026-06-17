package dev.himanshu.bookflow.presentation.screens.favorite

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import dev.himanshu.bookflow.coreUi.error.ErrorUi
import dev.himanshu.bookflow.coreUi.loader.Loader
import dev.himanshu.bookflow.presentation.screens.favorite.components.FavoriteSuccessCase

@Composable
fun FavoriteScreen(
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit,
    onBackClick: () -> Unit
) {

    val viewModel = hiltViewModel<FavoriteViewModel>()

    FavoriteScreenContent(
        modifier = modifier, uiState = viewModel.uiState, onClick = onClick,
        onBackClick = onBackClick,
        onDelete = viewModel::onDelete
    )

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreenContent(
    modifier: Modifier = Modifier,
    uiState: FavoriteUiState,
    onClick: (String) -> Unit,
    onBackClick: () -> Unit,
    onDelete: (String) -> Unit
) {

    Scaffold(
        modifier = modifier.fillMaxSize(), topBar = {
            TopAppBar(title = {
                Text("Favorites")
            }, navigationIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowBack, contentDescription = null,
                    modifier = Modifier.clickable {
                        onBackClick.invoke()
                    })
            })
        }) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {


            when {
                uiState.isLoading -> Loader.Simple()

                uiState.error.isNotEmpty() -> ErrorUi.Simple(message = uiState.error)

                uiState.favorites != null -> FavoriteSuccessCase(
                    favorites = uiState.favorites,
                    onClick = onClick,
                    onDelete = onDelete
                )
            }
        }
    }
}

