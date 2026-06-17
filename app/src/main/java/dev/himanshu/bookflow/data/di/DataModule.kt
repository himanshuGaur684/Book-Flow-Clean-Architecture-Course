package dev.himanshu.bookflow.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.himanshu.bookflow.coreDatabase.dao.BookDao
import dev.himanshu.bookflow.data.api.BookApi
import dev.himanshu.bookflow.data.mappers.BookEntityToFavBookMapper
import dev.himanshu.bookflow.data.mappers.BookItemDtoToBookDetailMapper
import dev.himanshu.bookflow.data.mappers.BookSearchResponseToBookMapper
import dev.himanshu.bookflow.data.mappers.FavBookToBookEntityMapper
import dev.himanshu.bookflow.data.repository.BookRepositoryImpl
import dev.himanshu.bookflow.data.repository.FavoriteRepositoryImpl
import dev.himanshu.bookflow.domain.repository.BookRepository
import dev.himanshu.bookflow.domain.repository.FavoriteRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object DataModule {

    //https://www.googleapis.com/books/v1/volumes/ptHZAAAAMAAJ?key=AIzaSyAwAKMQb9DAXw04R4BFjxtBUMei9gfAoYg

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://www.googleapis.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideBookApi(retrofit: Retrofit): BookApi {
        return retrofit.create<BookApi>(BookApi::class.java)
    }

    @Provides
    fun provideBookRepository(
        bookApi: BookApi,
        bookSearchResponseToBookMapper: BookSearchResponseToBookMapper,
        bookItemDtoToBookDetailMapper: BookItemDtoToBookDetailMapper
    ): BookRepository {
        return BookRepositoryImpl(
            bookApi = bookApi,
            bookSearchResponseToBookMapper = bookSearchResponseToBookMapper,
            bookItemDtoToBookDetailMapper = bookItemDtoToBookDetailMapper,
        )
    }

    @Provides
    fun provideFavoriteBookRepoImpl(
        bookDao: BookDao,
        favBookToBookEntityMapper: FavBookToBookEntityMapper,
        bookEntityToFavBookMapper: BookEntityToFavBookMapper
    ): FavoriteRepository {
        return FavoriteRepositoryImpl(
            bookDao = bookDao,
            favBookToBookEntityMapper = favBookToBookEntityMapper,
            bookEntityToFavBookMapper = bookEntityToFavBookMapper
        )
    }


}