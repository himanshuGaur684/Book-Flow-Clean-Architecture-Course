package dev.himanshu.bookflow.data.mappers

import dev.himanshu.bookflow.data.model.ItemDto
import dev.himanshu.bookflow.domain.model.BookDetail
import javax.inject.Inject

class BookItemDtoToBookDetailMapper @Inject constructor() {

    fun map(from: ItemDto): BookDetail {
        return BookDetail(
            id = from.id.toString(),
            title = from.volumeInfo?.title.orEmpty(),
            imageUrl = from.volumeInfo?.imageLinks?.thumbnail.orEmpty(),
            authorName = from.volumeInfo?.authors?.firstOrNull().orEmpty(),
            publishedDate = from.volumeInfo?.publishedDate.orEmpty(),
            description = from.volumeInfo?.description.orEmpty(),
        )
    }

}