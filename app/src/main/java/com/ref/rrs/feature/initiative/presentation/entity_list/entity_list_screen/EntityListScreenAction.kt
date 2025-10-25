package com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen

import com.ref.rrs.feature.initiative.domain.model.Entity

sealed interface EntityListScreenAction {
    data class OnQueryChange(val query: String) : EntityListScreenAction
    data class OnPhotographersRequested(val initiativeId: String) : EntityListScreenAction
    data class OnBeneficiariesRequested(val initiativeId: String) : EntityListScreenAction
    data class OnVolunteersRequested(val initiativeId: String) : EntityListScreenAction
    /*data class OnPhotographerListChange(val photographers: List<Entity.Photographer>) : EntityListScreenAction
    data class OnBeneficiaryListChange(val beneficiaries: List<Entity.Beneficiary>) : EntityListScreenAction
    data class OnVolunteersListChange(val volunteers: List<Entity.Volunteer>) : EntityListScreenAction*/
    data class OnItemsChange<T>(val items: List<T>) : EntityListScreenAction
}