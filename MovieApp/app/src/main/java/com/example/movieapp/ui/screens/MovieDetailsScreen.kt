
package com.example.movieapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.movieapp.model.Movie

@Composable
fun MovieDetailsScreen(
    movie: Movie?,
    isLoading: Boolean,
    error: String?,
    onAddToTop10: (() -> Unit)? = null,
    isAlreadyInTop10: Boolean = false,
    isTop10Full: Boolean = false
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
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (movie != null) {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.headlineMedium
            )

            Text(text = "Release date: ${movie.releaseDate}")
            Text(text = "Rating: ${movie.voteAverage}/10")
            Text(text = movie.overview)

            // Only show this button when an add action is provided.
            if (onAddToTop10 != null) {
                Button(
                    onClick = onAddToTop10,
                    enabled = !isAlreadyInTop10 && !isTop10Full
                ) {
                    Text(
                        when {
                            isAlreadyInTop10 -> "Already in Top 10"
                            isTop10Full -> "Top 10 is full"
                            else -> "Add to Top 10"
                        }
                    )
                }
            }
        }
    }
}
