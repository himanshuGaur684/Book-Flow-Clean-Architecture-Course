package dev.himanshu.bookflow.data.repository

import dev.himanshu.bookflow.coreDatabase.dao.BookDao
import dev.himanshu.bookflow.data.mappers.BookEntityToFavBookMapper
import dev.himanshu.bookflow.data.mappers.FavBookToBookEntityMapper
import dev.himanshu.bookflow.domain.model.FavBook
import dev.himanshu.bookflow.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteRepositoryImpl(
    private val bookDao: BookDao,
    private val favBookToBookEntityMapper: FavBookToBookEntityMapper,
    private val bookEntityToFavBookMapper: BookEntityToFavBookMapper
) : FavoriteRepository {
    override suspend fun insert(book: FavBook) {
        val bookEntity = favBookToBookEntityMapper.map(book)
        bookDao.insertBook(bookEntity)
    }

    override suspend fun delete(id: String) {
        bookDao.deleteBook(id)
    }

    override fun getFavBooks(): Flow<List<FavBook>> {
        return bookDao.getBooks()
            .map { it.map { bookEntityToFavBookMapper.map(it) } }
    }

    override suspend fun doesBookExists(id: String): Boolean {
        return bookDao.doesBookExists(id)
    }


}