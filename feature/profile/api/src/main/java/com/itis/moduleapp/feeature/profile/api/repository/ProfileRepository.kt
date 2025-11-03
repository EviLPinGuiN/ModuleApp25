package com.itis.moduleapp.feeature.profile.api.repository

import com.itis.moduleapp.feeature.profile.api.model.Profile

interface ProfileRepository {
    suspend fun getProfile(): Profile
    suspend fun saveProfile(profile: Profile)
    suspend fun updateProfile(profile: Profile)
    suspend fun deleteProfile(profile: Profile)
}