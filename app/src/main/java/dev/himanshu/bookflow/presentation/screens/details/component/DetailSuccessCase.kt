package dev.himanshu.bookflow.presentation.screens.details.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.himanshu.bookflow.coreUi.appBars.AppBars.NavigationBackWithAction
import dev.himanshu.bookflow.presentation.screens.details.BookDetailUiModel

@Composable
internal fun DetailSuccessCase(
    bookDetailUiModel: BookDetailUiModel,
    onBackClick: () -> Unit,
    onFavoriteToggle: (Boolean) -> Unit
) {
    val scrollState = rememberScrollState()


    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .verticalScroll(scrollState)
                .fillMaxSize()
        )
        {
            BookDetailImage(bookDetailUiModel)
            VolumeInformation(bookDetailUiModel)
        }

        NavigationBackWithAction(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .padding(vertical = 12.dp),
            imageVector = if (bookDetailUiModel.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
            onBackClick = onBackClick,
            onActionClick = {
                onFavoriteToggle.invoke(bookDetailUiModel.isFavorite)
            }
        )
    }
}