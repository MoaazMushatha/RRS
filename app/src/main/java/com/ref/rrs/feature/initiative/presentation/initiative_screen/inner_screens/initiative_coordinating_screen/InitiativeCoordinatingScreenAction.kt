package com.ref.rrs.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen

sealed interface InitiativeCoordinatingScreenAction {
    data class OnBeneficiariesCountRequested(val initiativeId: String) : InitiativeCoordinatingScreenAction
    data class OnVolunteersCountRequested(val initiativeId: String) : InitiativeCoordinatingScreenAction
    data class OnSuppliesCountRequested(val initiativeId: String) : InitiativeCoordinatingScreenAction
    data class OnAttachmentsCountRequested(val initiativeId: String) : InitiativeCoordinatingScreenAction
    data class OnTransportsCountRequested(val initiativeId: String) : InitiativeCoordinatingScreenAction
    data class OnPhotographersCountRequested(val initiativeId: String) : InitiativeCoordinatingScreenAction
}