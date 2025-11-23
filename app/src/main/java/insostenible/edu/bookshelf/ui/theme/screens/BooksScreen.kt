package insostenible.edu.bookshelf.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import insostenible.edu.bookshelf.model.BookItem
import androidx.lifecycle.viewmodel.compose.viewModel
import insostenible.edu.bookshelf.R


@Composable
fun BooksScreen(viewModel: BooksViewModel = viewModel()) {

    Scaffold(
        topBar = {
            BooksTopAppBar()
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            when (val state = viewModel.uiState) {
                is BooksUiState.Loading -> LoadingScreen(modifier = Modifier.fillMaxSize())
                is BooksUiState.Error -> ErrorScreen { viewModel.loadBooks("android") }
                is BooksUiState.Success -> BooksGrid(books = state.books)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BooksTopAppBar() {
    androidx.compose.material3.CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Bookshelf",
                style = MaterialTheme.typography.titleLarge
            )
        },
        colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    )
}



@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Cargando libros...", style = MaterialTheme.typography.titleLarge)
        Image(painterResource(R.drawable.loading), null)
    }
}


@Composable
fun ErrorScreen(onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Error al cargar los libros.", style = MaterialTheme.typography.titleLarge)
        Button(onClick = onRetry, modifier = Modifier.padding(top = 12.dp)) {
            Text("Reintentar")
        }
    }
}


@Composable
fun BooksGrid(books: List<BookItem>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        modifier = Modifier.padding(8.dp)
    ) {
        items(books) { book ->
            BookCard(book)
        }
    }
}

@Composable
fun BookCard(book: BookItem) {

    val image = book.volumeInfo.imageLinks?.thumbnail
        ?.replace("http://", "https://")

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            AsyncImage(
                model = image,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Text(
                book.volumeInfo.title,
                modifier = Modifier.padding(8.dp),
                maxLines = 3
            )
        }
    }
}
