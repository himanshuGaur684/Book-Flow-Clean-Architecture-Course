package dev.himanshu.bookflow.presentation.screens.search.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.himanshu.bookflow.presentation.screens.search.BookUiModel

@Composable
fun BookList(
    books: List<BookUiModel>,
    onClick: (String) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(books) { item ->
            BookItemUi(item, onClick)
        }
    }
}