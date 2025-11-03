package com.itis.moduleapp.feeature.profile.impl.data

import com.itis.moduleapp.feeature.profile.api.model.Profile
import com.itis.moduleapp.feeature.profile.api.repository.ProfileRepository
import com.itis.moduleapp.feeature.profile.impl.data.datasource.local.LocalDataSource
import com.itis.moduleapp.feeature.profile.impl.data.datasource.memory.MemoryDataSource
import com.itis.moduleapp.feeature.profile.impl.data.datasource.remote.RemoteDataSource

internal class ProfileRepositoryImpl(
    private val memoryDataSource: MemoryDataSource,
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource,
) : ProfileRepository {
    override suspend fun getProfile(): Profile {
        TODO("Not yet implemented")
    }

    override suspend fun saveProfile(profile: Profile) {
        TODO("Not yet implemented")
    }

    override suspend fun updateProfile(profile: Profile) {
        TODO("Not yet implemented")
    }

    override suspend fun deleteProfile(profile: Profile) {
        TODO("Not yet implemented")
    }
}