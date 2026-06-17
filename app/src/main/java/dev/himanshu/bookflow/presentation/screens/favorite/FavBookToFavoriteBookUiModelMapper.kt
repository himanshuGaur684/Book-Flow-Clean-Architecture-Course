package dev.himanshu.bookflow.presentation.screens.favorite

import dev.himanshu.bookflow.domain.model.FavBook

object FavBookToFavoriteBookUiModelMapper {

    fun map(from: FavBook): FavoriteBookUiModel {
        return FavoriteBookUiModel(
            title = from.title,
            id = from.id,
            imageUrl = from.imageUrl
        )
    }

}