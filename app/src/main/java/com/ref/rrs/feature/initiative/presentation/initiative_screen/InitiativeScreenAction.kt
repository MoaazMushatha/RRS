package com.ref.rrs.feature.initiative.presentation.initiative_screen

sealed interface InitiativeScreenAction {
    data class OnSelectedIndexChange(val index: Int) : InitiativeScreenAction
}