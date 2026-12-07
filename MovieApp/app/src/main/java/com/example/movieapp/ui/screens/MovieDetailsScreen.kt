
package com.example.movieapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movieapp.model.Movie

@Composable
fun MovieDetailsScreen(
    movie: Movie?,
    isLoading: Boolean,
    error: String?
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        if (isLoading) {
            CircularProgressIndicator()
        }

        if (error != null) {
            Text(text = error)
        }

        if (movie != null) {
            Text(text = movie.title)

            Text(text = "Release date: ${movie.releaseDate}")

            Text(text = "Rating: ${movie.voteAverage}/10")

            Text(text = movie.overview)
        }
    }
}
