
package com.example.movieapp.data.repository

import com.example.movieapp.data.local.TopMovie
import com.example.movieapp.data.local.TopMovieDao
import kotlinx.coroutines.flow.Flow

class TopMovieRepository(
    private val topMovieDao: TopMovieDao
) {

    fun getTopMovies(profileId: Int): Flow<List<TopMovie>> {
        return topMovieDao.getTopMovies(profileId)
    }

    suspend fun addMovie(topMovie: TopMovie) {
        if (topMovieDao.getMovieCount(topMovie.profileId) >= 10) {
            return
        }

        topMovieDao.insertTopMovie(topMovie)
    }

    suspend fun removeMovie(topMovie: TopMovie) {
        topMovieDao.deleteTopMovie(topMovie)
    }

    suspend fun updateMovie(topMovie: TopMovie) {
        topMovieDao.updateTopMovie(topMovie)
    }
}
