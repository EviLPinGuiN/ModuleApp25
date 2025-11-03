package com.itis.moduleapp.feeature.profile.api.usecase

import com.itis.moduleapp.feeature.profile.api.model.Profile

interface GetProfileUseCase {

    suspend operator fun invoke(): Profile
}