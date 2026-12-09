package com.example.movieapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

object ProfileRole {
    const val CURATOR = "CURATOR"
    const val CRITIC = "CRITIC"
}

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

    val photoUri: String?,

    val role: String
)