
package com.example.movieapp.data.repository

import com.example.movieapp.data.remote.TmdbApiService
import com.example.movieapp.model.Movie

class MovieRepository(
    private val api: TmdbApiService
) {

    suspend fun getPopularMovies(): List<Movie> {
        return api.getPopularMovies().results
    }

    suspend fun getNowPlayingMovies(): List<Movie> {
        return api.getNowPlayingMovies().results
    }

    suspend fun getUpcomingMovies(): List<Movie> {
        return api.getUpcomingMovies().results
    }

    suspend fun getTopRatedMovies(): List<Movie> {
        return api.getTopRatedMovies().results
    }

    suspend fun searchMovies(query: String): List<Movie> {
        return api.searchMovies(query).results
    }

    suspend fun getMovieDetails(movieId: Int): Movie {
        return api.getMovieDetails(movieId)
    }
}
