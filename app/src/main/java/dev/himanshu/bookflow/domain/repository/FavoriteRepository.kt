package dev.himanshu.bookflow.domain.repository

import dev.himanshu.bookflow.domain.model.FavBook
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {

    suspend fun insert(book: FavBook)

    suspend fun delete(id: String)


    fun getFavBooks(): Flow<List<FavBook>>


    suspend fun doesBookExists(id: String): Boolean
}