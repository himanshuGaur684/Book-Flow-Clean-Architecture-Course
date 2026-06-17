package dev.himanshu.bookflow.domain.repository

import dev.himanshu.bookflow.domain.model.Book
import dev.himanshu.bookflow.domain.model.BookDetail

interface BookRepository {

    suspend fun searchBooks(q: String): Result<List<Book>>


    suspend fun getBookDetails(id: String): Result<BookDetail>
}