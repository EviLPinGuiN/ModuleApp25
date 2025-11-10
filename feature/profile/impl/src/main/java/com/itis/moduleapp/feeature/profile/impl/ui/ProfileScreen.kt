package com.itis.moduleapp.feeature.profile.impl.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itis.moduleapp.feeature.profile.impl.ui.common.collectEffect
import com.itis.moduleapp.feeature.profile.impl.ui.model.ProfileEffect
import com.itis.moduleapp.feeature.profile.impl.ui.model.ProfileEvent
import com.itis.moduleapp.feeature.profile.impl.ui.model.ProfileScreenState
import com.itis.moduleapp.feeature.profile.impl.ui.model.ProfileViewState

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = viewModel(),
//    viewModel: ProfileViewModel = koinViewModel()
) {

    val state by viewModel.viewState.collectAsStateWithLifecycle()

    viewModel.collectEffect {
        when (it) {
            ProfileEffect.CloseScreen -> TODO()
            is ProfileEffect.NavigateToAuth -> TODO()
            is ProfileEffect.ShowSnackbar -> TODO()
        }
    }

    ProfileView(
        state = state,
        eventConsumer = viewModel::handleEvent
    )
}

@Composable
private fun ProfileView(
    state: ProfileViewState,
    eventConsumer: (ProfileEvent) -> Unit,
) {
    Column {
        BasicTextField(
            value = state.email,
            onValueChange = {
                eventConsumer(ProfileEvent.OnEmailChange(it))
            }
        )
    }
}

@Composable
//@Preview
private fun ProfileView_Preview() {
    ProfileView(
        state = ProfileViewState(
            type = ProfileScreenState.Content,
            title = "asd",
            continueButtonText = "button",
            email = "test@mail.ru",
            emailError = null
        ),
        eventConsumer = {}
    )
}