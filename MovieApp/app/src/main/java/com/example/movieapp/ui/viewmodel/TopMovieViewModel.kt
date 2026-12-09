
package com.example.movieapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.local.ProfileDatabase
import com.example.movieapp.data.local.TopMovie
import com.example.movieapp.data.repository.TopMovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class TopMovieViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = TopMovieRepository(
        ProfileDatabase.getDatabase(application).topMovieDao()
    )

    fun getTopMovies(profileId: Int): Flow<List<TopMovie>> {
        return repository.getTopMovies(profileId)
    }

    fun addMovie(profileId: Int, movieId: Int) {
        viewModelScope.launch {
            val movies = repository.getTopMovies(profileId).first()

            if (movies.size < 10 && movies.none { it.movieId == movieId }) {
                repository.addMovie(
                    TopMovie(
                        profileId = profileId,
                        movieId = movieId,
                        position = (movies.maxOfOrNull { it.position } ?: 0) + 1
                    )
                )
            }
        }
    }

    fun removeMovie(movie: TopMovie) {
        viewModelScope.launch {
            repository.removeMovie(movie)
        }
    }
}
