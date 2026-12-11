package com.example.movieapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.local.Profile
import com.example.movieapp.data.local.ProfileDatabase
import com.example.movieapp.data.repository.ProfileRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import com.example.movieapp.data.local.ProfileRole
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProfileRepository(
        ProfileDatabase.getDatabase(application).profileDao()
    )

    val profiles = repository.getAllProfiles().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun saveProfile(
        id: Int?,
        name: String,
        photoUri: String?,
        role: String
    ) {
        viewModelScope.launch {

            val profile = Profile(
                id = id ?: 0,
                name = name,
                photoUri = photoUri,
                role = ProfileRole.normalize(role)
            )

            if (id == null) {
                repository.insertProfile(profile)
            } else {
                repository.updateProfile(profile)
            }
        }
    }

    fun deleteProfile(profile: Profile) {
        viewModelScope.launch {
            repository.deleteProfile(profile)
        }
    }
}