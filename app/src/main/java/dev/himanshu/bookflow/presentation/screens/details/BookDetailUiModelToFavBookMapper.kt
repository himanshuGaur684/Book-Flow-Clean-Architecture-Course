package dev.himanshu.bookflow.presentation.screens.details

import dev.himanshu.bookflow.domain.model.FavBook

object BookDetailUiModelToFavBookMapper {

    fun map(from: BookDetailUiModel): FavBook {
        return FavBook(
            id = from.id,
            imageUrl = from.imageUrl,
            title = from.title
        )
    }

}