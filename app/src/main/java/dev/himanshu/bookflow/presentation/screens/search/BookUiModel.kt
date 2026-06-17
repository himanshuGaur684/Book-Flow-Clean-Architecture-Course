package dev.himanshu.bookflow.presentation.screens.search

import androidx.compose.runtime.Immutable

@Immutable
data class BookUiModel(
    val id: String,
    val title: String,
    val authorName: String,
    val publishDate: String,
    val imageUrl: String
) {

    companion object {
        fun preview(): BookUiModel {
            return BookUiModel(
                id = "fkaljdfalkjf",
                title = "Harry Potter",
                authorName = "Himanshu Gaur",
                publishDate = "12-12-12",
                imageUrl = "jfalkjfafajsdflk"
            )
        }

        fun previewBookUIModels(): List<BookUiModel> {
            return listOf(
                BookUiModel(
                    id = "fkaljdfalkjf",
                    title = "Harry Potter",
                    authorName = "Himanshu Gaur",
                    publishDate = "12-12-12",
                    imageUrl = "jfalkjfafajsdflk"
                ),
                BookUiModel(
                    id = "iuijifioafdsdfa",
                    title = "Harry Potter",
                    authorName = "Himanshu Gaur",
                    publishDate = "12-12-12",
                    imageUrl = "jfalkjfafajsdflk"
                )
            )
        }
    }

}
