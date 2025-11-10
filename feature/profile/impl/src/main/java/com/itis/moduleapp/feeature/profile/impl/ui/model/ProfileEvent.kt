package com.itis.moduleapp.feeature.profile.impl.ui.model

sealed class ProfileEvent {

    data class OnEmailChange(val text: String) : ProfileEvent()
    data class OnItemClick(val id: Int) : ProfileEvent()
    data object OnLoginClick : ProfileEvent()
}