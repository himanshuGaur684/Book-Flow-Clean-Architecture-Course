package dev.himanshu.bookflow.data.mappers

import dev.himanshu.bookflow.data.model.BookSearchResponse
import dev.himanshu.bookflow.domain.model.Book
import javax.inject.Inject

class BookSearchResponseToBookMapper @Inject constructor() {

    fun map(from: BookSearchResponse): List<Book> {
        return with(from) {
            items?.map { bookDto ->
                Book(
                    id = bookDto.id.orEmpty(),
                    title = bookDto.volumeInfo?.title.orEmpty(),
                    authorName = bookDto.volumeInfo?.authors?.firstOrNull().orEmpty(),
                    publishDate = bookDto.volumeInfo?.publishedDate.orEmpty(),
                    imageUrl = bookDto.volumeInfo?.imageLinks?.smallThumbnail.orEmpty()
                )
            } ?: emptyList()
        }
    }
}