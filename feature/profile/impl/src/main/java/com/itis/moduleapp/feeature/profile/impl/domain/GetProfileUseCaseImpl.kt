package com.itis.moduleapp.feeature.profile.impl.domain

import com.itis.moduleapp.feeature.profile.api.model.Profile
import com.itis.moduleapp.feeature.profile.api.repository.ProfileRepository
import com.itis.moduleapp.feeature.profile.api.usecase.GetProfileUseCase

internal class GetProfileUseCaseImpl(
    private val profileRepository: ProfileRepository,
) : GetProfileUseCase {
    override suspend fun invoke(): Profile {
        return profileRepository.getProfile()
    }
}