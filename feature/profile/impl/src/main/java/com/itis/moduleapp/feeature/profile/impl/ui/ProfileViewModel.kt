package com.itis.moduleapp.feeature.profile.impl.ui

import com.itis.moduleapp.feeature.profile.impl.ui.common.BaseViewModel
import com.itis.moduleapp.feeature.profile.impl.ui.model.ProfileEffect
import com.itis.moduleapp.feeature.profile.impl.ui.model.ProfileEvent
import com.itis.moduleapp.feeature.profile.impl.ui.model.ProfileViewState

class ProfileViewModel : BaseViewModel<ProfileViewState, ProfileEffect, ProfileEvent>(
    initState = ProfileViewState()
) {

    override fun handleEvent(event: ProfileEvent) {
        when (event) {
            is ProfileEvent.OnItemClick -> onItemClick(event.id)
            is ProfileEvent.OnEmailChange -> onEmailChange(event.text)
            ProfileEvent.OnLoginClick -> onLoginClick()
        }
    }

    private fun onItemClick(id: Int) {

    }

    private fun onEmailChange(text: String) {
        state {
            copy(
                email = text,
                emailError = validateEmail(text)
            )
        }
    }

    private fun onLoginClick() {
        effect(newEffect = ProfileEffect.NavigateToAuth("profile"))
    }

    private fun validateEmail(email: String): String? {
        return when {
            email.isEmpty() -> "Почта пустая"
            email.length > 5 -> "Maloooo"
            else -> null
        }
    }
}