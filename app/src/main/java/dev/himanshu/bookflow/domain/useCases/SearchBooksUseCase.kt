package dev.himanshu.bookflow.domain.useCases

import dev.himanshu.bookflow.domain.repository.BookRepository
import javax.inject.Inject

class SearchBooksUseCase @Inject constructor(private val bookRepository: BookRepository) {

    suspend operator fun invoke(q: String) = bookRepository.searchBooks(q)

}