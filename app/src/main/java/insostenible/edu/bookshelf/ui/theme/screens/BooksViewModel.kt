package insostenible.edu.bookshelf.ui.theme.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import insostenible.edu.bookshelf.model.BookItem
import insostenible.edu.bookshelf.data.BooksRepository
import insostenible.edu.bookshelf.data.NetworkBooksRepository
import kotlinx.coroutines.launch

sealed interface BooksUiState {
    object Loading : BooksUiState
    object Error : BooksUiState
    data class Success(val books: List<BookItem>) : BooksUiState
}
class BooksViewModel(
    private val repository: BooksRepository = NetworkBooksRepository()
) : ViewModel() {

    var uiState by mutableStateOf<BooksUiState>(BooksUiState.Loading)
        private set

    init {
        loadBooks("android")
    }

    fun loadBooks(query: String) {
        viewModelScope.launch {
            uiState = BooksUiState.Loading
            try {
                val result = repository.getBooks(query)
                uiState = BooksUiState.Success(result)
            } catch (e: Exception) {
                uiState = BooksUiState.Error
            }
        }
    }
}

