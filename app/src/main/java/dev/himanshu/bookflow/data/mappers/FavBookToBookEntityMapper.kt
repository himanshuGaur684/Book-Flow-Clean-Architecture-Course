package dev.himanshu.bookflow.data.mappers

import dev.himanshu.bookflow.coreDatabase.entities.BookEntity
import dev.himanshu.bookflow.domain.model.FavBook
import javax.inject.Inject

class FavBookToBookEntityMapper @Inject constructor() {
    fun map(from: FavBook): BookEntity{
        return BookEntity(
            id = from.id,
            imageUrl = from.imageUrl,
            title = from.title,
        )
    }
}