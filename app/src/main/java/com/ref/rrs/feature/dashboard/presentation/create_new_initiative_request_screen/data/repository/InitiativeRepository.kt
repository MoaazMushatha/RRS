package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository

import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.utils.Resource


interface InitiativeRepository {

    suspend fun addInitiative(initiative: Initiative): Resource<String>

    suspend fun getAllInitiatives(): Resource<List<Initiative>>

    suspend fun getInitiativeById(id: String): Resource<Initiative>

    suspend fun updateInitiative(initiative: Initiative): Resource<Unit>

    suspend fun deleteInitiative(id: String): Resource<Unit>

    suspend fun getInitiativesByStatus(status: InitiativeStatus): Resource<List<Initiative>>
}