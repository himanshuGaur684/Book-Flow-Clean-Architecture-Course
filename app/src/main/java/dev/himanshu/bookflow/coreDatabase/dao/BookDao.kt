package dev.himanshu.bookflow.coreDatabase.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import dev.himanshu.bookflow.coreDatabase.entities.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(bookEntity: BookEntity)


    @Query("DELETE FROM BookEntity WHERE id=:id")
    suspend fun deleteBook(id: String)


    @Query("SELECT * FROM BookEntity")
    fun getBooks(): Flow<List<BookEntity>>


    @Query("SELECT EXISTS (SELECT 1 FROM BookEntity WHERE id = :id)")
    suspend fun doesBookExists(id: String): Boolean


}