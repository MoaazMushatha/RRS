package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_born_screen

sealed interface InitiativeBornScreenAction {
    data object OnDescriptionExpandedChange : InitiativeBornScreenAction
}