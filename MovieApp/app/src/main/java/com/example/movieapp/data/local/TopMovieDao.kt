
package com.example.movieapp.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TopMovieDao {

    @Query("""
        SELECT * FROM top_movies
        WHERE profileId = :profileId
        ORDER BY position ASC
    """)
    fun getTopMovies(profileId: Int): Flow<List<TopMovie>>

    @Insert
    suspend fun insertTopMovie(topMovie: TopMovie)

    @Delete
    suspend fun deleteTopMovie(topMovie: TopMovie)

    @Update
    suspend fun updateTopMovie(topMovie: TopMovie)

    @Query("""
        SELECT COUNT(*) FROM top_movies
        WHERE profileId = :profileId
    """)
    suspend fun getMovieCount(profileId: Int): Int
}
