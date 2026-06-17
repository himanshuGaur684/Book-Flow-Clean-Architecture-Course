package dev.himanshu.bookflow.data.mappers

import dev.himanshu.bookflow.coreDatabase.entities.BookEntity
import dev.himanshu.bookflow.domain.model.FavBook
import jakarta.inject.Inject

class BookEntityToFavBookMapper @Inject constructor() {

    fun map(from: BookEntity): FavBook {
        return FavBook(
            id = from.id,
            imageUrl = from.imageUrl,
            title = from.title
        )
    }
}