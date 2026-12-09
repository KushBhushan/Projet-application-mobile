package com.example.movieapp.data.repository

import com.example.movieapp.data.local.Profile
import com.example.movieapp.data.local.ProfileDao
import kotlinx.coroutines.flow.Flow

class ProfileRepository(
    private val profileDao: ProfileDao
) {

    fun getAllProfiles(): Flow<List<Profile>> {
        return profileDao.getAllProfiles()
    }

    suspend fun insertProfile(profile: Profile) {
        profileDao.insertProfile(profile)
    }

    suspend fun updateProfile(profile: Profile) {
        profileDao.updateProfile(profile)
    }

    suspend fun deleteProfile(profile: Profile) {
        profileDao.deleteProfile(profile)
    }
}