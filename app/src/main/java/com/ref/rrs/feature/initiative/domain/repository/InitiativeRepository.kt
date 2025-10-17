package com.ref.rrs.feature.initiative.domain.repository

import com.ref.rrs.feature.initiative.domain.model.Initiative

interface InitiativeRepository {

    suspend fun getInitiative(initiativeId: String): Initiative
}