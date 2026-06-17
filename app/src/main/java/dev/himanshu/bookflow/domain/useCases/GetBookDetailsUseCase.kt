package dev.himanshu.bookflow.domain.useCases

import dev.himanshu.bookflow.domain.model.BookDetail
import dev.himanshu.bookflow.domain.repository.BookRepository
import dev.himanshu.bookflow.domain.repository.FavoriteRepository
import javax.inject.Inject

class GetBookDetailsUseCase @Inject constructor(
    private val bookRepository: BookRepository,
    private val favoriteRepository: FavoriteRepository
) {

    suspend operator fun invoke(id: String): Result<BookDetail> {
        val isExists = favoriteRepository.doesBookExists(id)
        return bookRepository.getBookDetails(id)
            .map { data ->
                data.copy(isFavorite = isExists)
            }
    }


}