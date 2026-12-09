
package com.example.movieapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.movieapp.model.Movie
import com.example.movieapp.ui.viewmodel.MovieUiState

@Composable
fun HomeScreen(
    uiState: MovieUiState,
    onMovieClick: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "Discover Movies",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        if (uiState.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.padding(16.dp)
            )
        }

        uiState.error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp)
            )
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item {
                MovieSection(
                    title = "Popular",
                    movies = uiState.popularMovies,
                    onMovieClick = onMovieClick
                )
            }

            item {
                MovieSection(
                    title = "Now Playing",
                    movies = uiState.nowPlayingMovies,
                    onMovieClick = onMovieClick
                )
            }

            item {
                MovieSection(
                    title = "Upcoming",
                    movies = uiState.upcomingMovies,
                    onMovieClick = onMovieClick
                )
            }

            item {
                MovieSection(
                    title = "Top Rated",
                    movies = uiState.topRatedMovies,
                    onMovieClick = onMovieClick
                )
            }
        }
    }
}

@Composable
private fun MovieSection(
    title: String,
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit
) {
    if (movies.isEmpty()) return

    Column(
        modifier = Modifier.padding(top = 16.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(
                start = 16.dp,
                bottom = 10.dp
            )
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(movies, key = { it.id }) { movie ->

                Card(
                    modifier = Modifier
                        .width(150.dp)
                        .clickable {
                            onMovieClick(movie.id)
                        }
                ) {
                    Column {

                        AsyncImage(
                            model = movie.posterPath?.let {
                                "https://image.tmdb.org/t/p/w342$it"
                            },
                            contentDescription = "${movie.title} poster",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp),
                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Text(
                                text = movie.title,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 2,
                                minLines = 2
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "★ ${"%.1f".format(movie.voteAverage)}",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = movie.releaseDate,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}
