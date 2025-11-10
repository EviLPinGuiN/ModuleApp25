package com.itis.moduleapp.feeature.profile.impl.ui.common

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.onEach

@Composable
@SuppressLint("ComposableNaming")
fun <Effect> BaseViewModel<*, Effect, *>.collectEffect(
    onCollect: (Effect) -> Unit,
) {
    LaunchedEffect(Unit) {
        effect.onEach {
            onCollect(it)
        }.collect()
    }
}
