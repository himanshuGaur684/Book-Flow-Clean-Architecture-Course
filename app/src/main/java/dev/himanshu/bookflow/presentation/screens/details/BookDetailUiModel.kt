package dev.himanshu.bookflow.presentation.screens.details

import androidx.compose.runtime.Immutable

@Immutable
data class BookDetailUiModel(
    val id: String,
    val title: String,
    val imageUrl: String,
    val publishedDate: String,
    val authorName: String,
    val description: String,

    val isFavorite: Boolean = false
) {
    companion object {

        fun preview(): BookDetailUiModel {
            return BookDetailUiModel(
                id = "fakljdfalkjflakfd",
                title = "Harry Potter",
                imageUrl = "flkasdfjalkjfla",
                publishedDate = "12-12-12",
                authorName = "Himanshu Gaur",
                description = "This is a very very very good book."
            )
        }


    }
}
