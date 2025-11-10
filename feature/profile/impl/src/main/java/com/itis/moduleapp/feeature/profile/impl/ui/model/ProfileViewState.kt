package com.itis.moduleapp.feeature.profile.impl.ui.model

import androidx.compose.runtime.Immutable

@Immutable
data class ProfileViewState(
    val type: ProfileScreenState = ProfileScreenState.Loading,
    val title: String = "",
    val continueButtonText: String = "",
    val email: String = "",
    val emailError: String? = null,
) {


    data class ProfileHeaderView(
        val title: String,
        val avatarUrl: String?,
    )
}

enum class ProfileScreenState {
    Loading, Error, Content
}

sealed class ProfileViewState2 {

    data class Content(
        val title: String,
        val continueButtonText: String,
        val email: String = "",
        val emailError: String? = null,
    ) : ProfileViewState2()

    data class Loading(val isLoading: Boolean) : ProfileViewState2()
    data class Error(val message: String) : ProfileViewState2()
}
