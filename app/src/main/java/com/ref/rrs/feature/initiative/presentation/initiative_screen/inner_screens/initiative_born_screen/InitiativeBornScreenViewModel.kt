package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_born_screen

import androidx.lifecycle.ViewModel
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

class InitiativeBornScreenViewModel : ViewModel() {

    private val _state = MutableStateFlow(InitiativeBornScreenState())
    val state = _state.asStateFlow()

    fun onAction(action: InitiativeBornScreenAction) {
        when(action) {
            InitiativeBornScreenAction.OnDescriptionExpandedChange -> {
                _state.update { it.copy(
                    descriptionExpanded = it.descriptionExpanded
                ) }
            }
        }
    }
}