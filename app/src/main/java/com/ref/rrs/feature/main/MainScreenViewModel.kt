package com.ref.rrs.feature.main

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainScreenViewModel : ViewModel() {

    private val _state = MutableStateFlow(MainScreenState())
    val state = _state.asStateFlow()

    fun onAction(action: MainScreenAction) {
        when(action) {
            is MainScreenAction.OnPageIndexChange -> {
                _state.update { it.copy(
                    pageIndex = action.index
                ) }
            }
        }
    }
}