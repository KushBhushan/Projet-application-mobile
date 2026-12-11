package com.example.movieapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

object ProfileRole {
    const val PURPLE = "PURPLE"
    const val BLUE = "BLUE"

    // Support profiles saved by the old version of the app.
    fun normalize(role: String): String {
        return when (role) {
            "CRITIC" -> PURPLE
            "CURATOR" -> BLUE
            PURPLE -> PURPLE
            else -> BLUE
        }
    }
}

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

    val photoUri: String?,

    val role: String
)