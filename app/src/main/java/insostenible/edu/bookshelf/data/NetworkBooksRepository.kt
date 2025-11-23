package insostenible.edu.bookshelf.data

import insostenible.edu.bookshelf.model.BookItem
import insostenible.edu.bookshelf.network.BooksApiClient

class NetworkBooksRepository : BooksRepository {

    private val api = BooksApiClient.api

    override suspend fun getBooks(query: String): List<BookItem> {
        val response = api.searchBooks(query)
        return response.items ?: emptyList()
    }

    override suspend fun getBook(id: String): BookItem {
        return api.getBookDetails(id)
    }
}