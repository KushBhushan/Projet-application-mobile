
package com.example.movieapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.remote.RetrofitInstance
import com.example.movieapp.data.repository.MovieRepository
import com.example.movieapp.model.Movie
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.util.Log

data class MovieUiState(
    val popularMovies: List<Movie> = emptyList(),
    val nowPlayingMovies: List<Movie> = emptyList(),
    val upcomingMovies: List<Movie> = emptyList(),
    val topRatedMovies: List<Movie> = emptyList(),
    val searchResults: List<Movie> = emptyList(),
    val selectedMovie: Movie? = null,
    val topListMovies: List<Movie> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class MovieViewModel : ViewModel() {

    private val repository =
        MovieRepository(RetrofitInstance.api)

    private val _uiState = MutableStateFlow(MovieUiState())
    val uiState: StateFlow<MovieUiState> = _uiState

    init {
        loadHomeMovies()
    }

//    fun loadPopularMovies() {
//        viewModelScope.launch {
//            _uiState.value = _uiState.value.copy(
//                isLoading = true,
//                error = null
//            )
//
//            try {
//                val movies = repository.getPopularMovies()
//
//                _uiState.value = _uiState.value.copy(
//                    popularMovies = movies,
//                    isLoading = false
//                )
//
//            } catch (e: CancellationException) {
//                throw e
//            } catch (e: Exception) {
//                _uiState.value = _uiState.value.copy(
//                    isLoading = false,
//                    error = e.message ?: "An error occurred"
//                )
//            }
//        }
//    }
fun loadPopularMovies() {
    viewModelScope.launch {
        Log.d("MovieViewModel", "Starting API request")

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            error = null
        )

        try {
            val movies = repository.getPopularMovies()

            Log.d("MovieViewModel", "Movies received: ${movies.size}")

            _uiState.value = _uiState.value.copy(
                popularMovies = movies,
                isLoading = false
            )

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e("MovieViewModel", "API request failed", e)

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = e.message ?: "An error occurred"
            )
        }
    }
}

    fun searchMovies(query: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            try {
                val movies = repository.searchMovies(query)

                _uiState.value = _uiState.value.copy(
                    searchResults = movies,
                    isLoading = false
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "An error occurred"
                )
            }
        }
    }

    fun loadMovieDetails(movieId: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                selectedMovie = null
            )

            try {
                val movie = repository.getMovieDetails(movieId)

                _uiState.value = _uiState.value.copy(
                    selectedMovie = movie,
                    isLoading = false
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "An error occurred"
                )
            }
        }
    }

    fun loadTopListMovies(movieIds: List<Int>) {
        viewModelScope.launch {
            try {
                val movies = movieIds.mapNotNull { id ->
                    try {
                        repository.getMovieDetails(id)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        null
                    }
                }

                _uiState.value = _uiState.value.copy(
                    topListMovies = movies
                )

            } catch (e: CancellationException) {
                throw e
            }
        }
    }

    fun loadHomeMovies() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            try {
                val popular = repository.getPopularMovies()
                val nowPlaying = repository.getNowPlayingMovies()
                val upcoming = repository.getUpcomingMovies()
                val topRated = repository.getTopRatedMovies()

                _uiState.value = _uiState.value.copy(
                    popularMovies = popular,
                    nowPlayingMovies = nowPlaying,
                    upcomingMovies = upcoming,
                    topRatedMovies = topRated,
                    isLoading = false
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unable to load movies"
                )
            }
        }
    }
}
