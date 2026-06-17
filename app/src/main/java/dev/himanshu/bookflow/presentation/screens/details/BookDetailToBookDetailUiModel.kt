package dev.himanshu.bookflow.presentation.screens.details

import dev.himanshu.bookflow.domain.model.BookDetail

object BookDetailToBookDetailUiModel {

    fun map(from: BookDetail): BookDetailUiModel {
        return BookDetailUiModel(
            id = from.id,
            title = from.title,
            imageUrl = from.imageUrl,
            publishedDate = from.publishedDate,
            authorName = from.authorName,
            description = from.description,
            isFavorite = from.isFavorite
        )
    }

}