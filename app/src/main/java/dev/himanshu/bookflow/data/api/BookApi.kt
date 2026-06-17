package dev.himanshu.bookflow.data.api

import dev.himanshu.bookflow.data.model.BookSearchResponse
import dev.himanshu.bookflow.data.model.ItemDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BookApi {

    //https://www.googleapis.com/books/v1/volumes/ptHZAAAAMAAJ?key=AIzaSyAwAKMQb9DAXw04R4BFjxtBUMei9gfAoYg

    // https://www.googleapis.com/books/v1/volumes?q=SOLID%20principles%20for%20Android%20Developers&maxResults=36&key=AIzaSyAwAKMQb9DAXw04R4BFjxtBUMei9gfAoYg
    @GET("books/v1/volumes/")
    suspend fun searchBooks(
        @Query("q") q: String,
        @Query("key") key: String = "AIzaSyAwAKMQb9DAXw04R4BFjxtBUMei9gfAoYg",
    ): Response<BookSearchResponse>


    //https://www.googleapis.com/books/v1/volumes/ptHZAAAAMAAJ?key=AIzaSyAwAKMQb9DAXw04R4BFjxtBUMei9gfAoYg


    @GET("books/v1/volumes/{id}")
    suspend fun getBookDetails(
        @Path("id") id:String,
        @Query("key") key: String = "AIzaSyAwAKMQb9DAXw04R4BFjxtBUMei9gfAoYg",
    ) : Response<ItemDto>

}