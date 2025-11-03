package com.itis.moduleapp.feeature.profile.impl

import com.itis.moduleapp.feeature.profile.api.usecase.GetProfileUseCase
import com.itis.moduleapp.feeature.profile.impl.ui.ProfileViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val profileModule = module {
    single {}
    factory {}
    viewModel {
        ProfileViewModel()
    }
}