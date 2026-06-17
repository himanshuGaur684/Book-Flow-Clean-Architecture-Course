package dev.himanshu.bookflow.data.repository

import dev.himanshu.bookflow.data.api.BookApi
import dev.himanshu.bookflow.data.mappers.BookItemDtoToBookDetailMapper
import dev.himanshu.bookflow.data.mappers.BookSearchResponseToBookMapper
import dev.himanshu.bookflow.domain.model.Book
import dev.himanshu.bookflow.domain.model.BookDetail
import dev.himanshu.bookflow.domain.repository.BookRepository

class BookRepositoryImpl(
    private val bookApi: BookApi,
    private val bookSearchResponseToBookMapper: BookSearchResponseToBookMapper,
    private val bookItemDtoToBookDetailMapper: BookItemDtoToBookDetailMapper
) : BookRepository {
    override suspend fun searchBooks(q: String): Result<List<Book>> {
        return try {
            val response = bookApi.searchBooks(q)
            if (response.isSuccessful) {
                val data = response.body()!!
                val books = bookSearchResponseToBookMapper.map(data)
                Result.success(books)
            } else {
                Result.failure(Exception("Something went wrong."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getBookDetails(id: String): Result<BookDetail> {
        return try {
            val response = bookApi.getBookDetails(id)
            if (response.isSuccessful) {
                val body = response.body()!!
                val bookDetail = bookItemDtoToBookDetailMapper.map(body,  )
                Result.success(bookDetail)
            } else {
                Result.failure(Exception("Something went wrong.."))
            }

        } catch (e: Exception) {
            Result.failure(e)
        }


    }
}