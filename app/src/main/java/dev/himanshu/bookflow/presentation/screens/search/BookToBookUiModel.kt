package dev.himanshu.bookflow.presentation.screens.search

import dev.himanshu.bookflow.domain.model.Book

object BookToBookUiModel {
    fun map(list: List<Book>): List<BookUiModel> {
        return list.map {
            BookUiModel(
                id = it.id,
                title = it.title,
                authorName = it.authorName,
                publishDate = it.publishDate,
                imageUrl = it.imageUrl
            )
        }
    }
}