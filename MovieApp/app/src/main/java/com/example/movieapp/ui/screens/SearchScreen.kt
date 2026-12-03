package com.example.movieapp.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SearchScreen(
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit
) {
    Column {
        movies.forEach { movie ->
            Button(
                onClick = {
                    onMovieClick(movie.id)
                }
            ) {
                Text(movie.title)
            }
        }
    }
}