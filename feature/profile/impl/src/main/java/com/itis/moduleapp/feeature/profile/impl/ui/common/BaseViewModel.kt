package com.itis.moduleapp.feeature.profile.impl.ui.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<State, Effect, Event>(
    initState: State,
) : ViewModel() {

    private val _viewState = MutableStateFlow(initState)
    val viewState: StateFlow<State>
        get() = _viewState.asStateFlow()

    private val _effect = MutableSharedFlow<Effect>()
    val effect: Flow<Effect>
        get() = _effect.asSharedFlow()

//    private val _effect2 = Channel<Effect>()
//    val effects2: Flow<Effect>
//        get() = _effect2.receiveAsFlow()

    protected fun state(state: State.() -> State) {
        val newValue = _viewState.value.state()
        _viewState.value = newValue
    }

    protected fun effect(newEffect: Effect) {
        viewModelScope.launch {
            _effect.emit(newEffect)
        }
    }

    abstract fun handleEvent(event: Event)
}