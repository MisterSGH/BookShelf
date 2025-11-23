package insostenible.edu.bookshelf.network

import insostenible.edu.bookshelf.model.BookItem
import insostenible.edu.bookshelf.model.BooksResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BooksApi {

    @GET("volumes")
    suspend fun searchBooks(
        @Query("q") query: String
    ): BooksResponse

    @GET("volumes/{id}")
    suspend fun getBookDetails(
        @Path("id") id: String
    ): BookItem
}