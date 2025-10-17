package com.ref.rrs.feature.initiative.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.ref.rrs.feature.initiative.domain.model.Initiative
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import kotlinx.coroutines.tasks.await

class InitiativeRepositoryImpl(
    private val firestore: FirebaseFirestore
) : InitiativeRepository {

    override suspend fun getInitiative(initiativeId: String): Initiative {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .get()
            .await()

        if(!document.exists())
            throw IllegalArgumentException("Initiative of {$initiativeId} not found")

        return Initiative(
            id = document.id,
            title = document.getString("title")!!,
            description = document.getString("description")!!,
            startDate = document.getDate("startDate")!!.time,
            endDate = document.getDate("endDate")!!.time,
            coordinatorId = document.getString("coordinatorId")!!,
            executorId = document.getString("executorId")!!,
            status = document.getString("status")!!
        )
    }
}