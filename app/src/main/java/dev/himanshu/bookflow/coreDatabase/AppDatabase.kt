package dev.himanshu.bookflow.coreDatabase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import dev.himanshu.bookflow.coreDatabase.dao.BookDao
import dev.himanshu.bookflow.coreDatabase.entities.BookEntity

@Database(entities = [BookEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    companion object {
        fun getInstance(context: Context) = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_db"
        ).fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }

    abstract fun getBookDao(): BookDao


}