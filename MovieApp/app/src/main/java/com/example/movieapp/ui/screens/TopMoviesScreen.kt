
package com.example.movieapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.movieapp.data.local.TopMovie
import com.example.movieapp.model.Movie
import com.example.movieapp.ui.viewmodel.MovieViewModel
import com.example.movieapp.ui.viewmodel.TopMovieViewModel

@Composable
fun TopMoviesScreen(
    profileId: Int,
    movieViewModel: MovieViewModel = viewModel(),
    topMovieViewModel: TopMovieViewModel = viewModel()
) {
    val movieState by movieViewModel.uiState.collectAsState()
    val savedMovies by topMovieViewModel
        .getTopMovies(profileId)
        .collectAsState(initial = emptyList())

    var searchQuery by remember { mutableStateOf("") }

    // Load TMDB details for movies saved in Room.
    LaunchedEffect(savedMovies) {
        movieViewModel.loadTopListMovies(
            savedMovies.map { it.movieId }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "My Top 10 Movies",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "${savedMovies.size}/10 movies selected",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = {
                searchQuery = it
                if (it.length >= 2) {
                    movieViewModel.searchMovies(it)
                }
            },
            label = { Text("Search movies") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        if (movieState.isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth()
            )
        }

        movieState.error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        // Search results
        if (searchQuery.length >= 2) {
            Text(
                text = "Search Results",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(movieState.searchResults) { movie ->
                    SearchMovieItem(
                        movie = movie,
                        alreadyAdded = savedMovies.any {
                            it.movieId == movie.id
                        },
                        isFull = savedMovies.size >= 10,
                        onAdd = {
                            topMovieViewModel.addMovie(
                                profileId = profileId,
                                movieId = movie.id
                            )
                        }
                    )
                }
            }
        } else {
            // Saved Top 10
            Text(
                text = "Your List",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = savedMovies,
                    key = { it.id }
                ) { savedMovie ->
                    val movie = movieState.topListMovies
                        .find { it.id == savedMovie.movieId }

                    if (movie != null) {
                        SavedMovieItem(
                            position = savedMovie.position,
                            movie = movie,
                            onRemove = {
                                topMovieViewModel.removeMovie(savedMovie)
                            }
                        )
                    } else {
                        Text("Loading movie...")
                    }
                }
            }
        }
    }
}

@Composable
fun SearchMovieItem(
    movie: Movie,
    alreadyAdded: Boolean,
    isFull: Boolean,
    onAdd: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = movie.posterPath?.let {
                    "https://image.tmdb.org/t/p/w200$it"
                },
                contentDescription = movie.title,
                modifier = Modifier.size(width = 65.dp, height = 95.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = movie.releaseDate.take(4),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = onAdd,
                enabled = !alreadyAdded && !isFull
            ) {
                Text(
                    when {
                        alreadyAdded -> "Added"
                        isFull -> "Full"
                        else -> "Add"
                    }
                )
            }
        }
    }
}

@Composable
fun SavedMovieItem(
    position: Int,
    movie: Movie,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "#$position",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.width(12.dp))

            AsyncImage(
                model = movie.posterPath?.let {
                    "https://image.tmdb.org/t/p/w200$it"
                },
                contentDescription = movie.title,
                modifier = Modifier.size(width = 65.dp, height = 95.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Rating: ${movie.voteAverage}/10",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            TextButton(onClick = onRemove) {
                Text("Remove")
            }
        }
    }
}
