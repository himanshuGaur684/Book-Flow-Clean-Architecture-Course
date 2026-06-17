package dev.himanshu.bookflow.presentation.screens.search.components

import androidx.compose.runtime.Composable
import dev.himanshu.bookflow.presentation.screens.search.BookUiModel

@Composable
fun SuccessSearchCase(
    books: List<BookUiModel>,
    onClick: (String) -> Unit
) {
    if (books.isEmpty()) {
        NoBookFound()
    } else {
        BookList(books, onClick)
    }
}