package dev.himanshu.bookflow.coreDatabase.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.himanshu.bookflow.coreDatabase.AppDatabase
import dev.himanshu.bookflow.coreDatabase.dao.BookDao
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppDatabaseModule {


    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    @Singleton
    @Provides
    fun provideBookDao(appDatabase: AppDatabase): BookDao {
        return appDatabase.getBookDao()
    }


}