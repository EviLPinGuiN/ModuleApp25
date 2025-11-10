package com.itis.moduleapp.feeature.profile.impl.ui.model

sealed class ProfileEffect {

    data class ShowSnackbar(val message: String): ProfileEffect()
    data object CloseScreen: ProfileEffect()
    data class NavigateToAuth(val source: String): ProfileEffect()
}