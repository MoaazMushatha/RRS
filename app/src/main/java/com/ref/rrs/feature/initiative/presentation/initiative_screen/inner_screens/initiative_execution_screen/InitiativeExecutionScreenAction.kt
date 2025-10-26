package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen

sealed interface InitiativeExecutionScreenAction {
    data class OnSuppliesCountRequested(val initiativeId: String) : InitiativeExecutionScreenAction
    data class OnBeneficiariesCountRequested(val initiativeId: String) : InitiativeExecutionScreenAction
    data class OnVolunteersCountRequested(val initiativeId: String) : InitiativeExecutionScreenAction
    data class OnMediaEvidencesCountRequested(val initiativeId: String) : InitiativeExecutionScreenAction
}