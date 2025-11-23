package insostenible.edu.bookshelf.data

import insostenible.edu.bookshelf.model.BookItem

interface BooksRepository {
    suspend fun getBooks(query: String): List<BookItem>
    suspend fun getBook(id: String): BookItem
}