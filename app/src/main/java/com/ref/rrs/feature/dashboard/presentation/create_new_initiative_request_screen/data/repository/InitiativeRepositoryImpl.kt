package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository



import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeCategory
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.utils.Resource

import kotlinx.coroutines.tasks.await
import java.util.Date
import javax.inject.Inject
import java.util.*

class InitiativeRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth

) : InitiativeRepository {

    override suspend fun addInitiative(initiative: Initiative): Resource<String> {
        return try {

            val documentRef = firestore.collection("initiatives").document()
            val initiativeId = documentRef.id

            val currentUser = auth.currentUser

            val initiativeData = hashMapOf(
                "id" to initiativeId,
                "title" to initiative.title,
                "description" to initiative.description,
                "category" to initiative.category.name,
                "startDate" to Timestamp(initiative.startDate),
                "endDate" to Timestamp(initiative.endDate),
                "coordinatorId" to initiative.coordinatorId,
                "executorId" to initiative.executorId,
                "createdBy" to currentUser?.uid ,
                "createdAt" to Timestamp(Date()),
//                "status" to initiative.status.name
            )

            documentRef.set(initiativeData).await()

            Resource.Success("Initiative created successfully")
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed creating initiative")
        }
    }

    override suspend fun getAllInitiatives(): Resource<List<Initiative>> {
        return try {
            val snapshot = firestore.collection("initiatives")
                .get()
                .await()

            val initiatives = snapshot.documents.map { document ->
                document.toInitiative()
            }
            Resource.Success(initiatives)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed gathering initiatives")
        }
    }

    override suspend fun getInitiativeById(id: String): Resource<Initiative> {
        return try {
            val document = firestore.collection("initiatives")
                .document(id)
                .get()
                .await()

            if (document.exists()) {
                Resource.Success(document.toInitiative())
            } else {
                Resource.Error("Initiative not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to get the initiative")
        }
    }

    override suspend fun updateInitiative(initiative: Initiative): Resource<Unit> {
        return try {
            val initiativeData = hashMapOf(
                "title" to initiative.title,
                "description" to initiative.description,
                "category" to initiative.category.name,
                "startDate" to Timestamp(initiative.startDate),
                "endDate" to Timestamp(initiative.endDate),
                "coordinatorId" to initiative.coordinatorId,
                "executorId" to initiative.executorId,
//                "status" to initiative.status.name
            )

            firestore.collection("initiatives")
                .document(initiative.id)
                .update(initiativeData as Map<String, Any>)
                .await()

            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed updating initiative")
        }
    }

    override suspend fun deleteInitiative(id: String): Resource<Unit> {
        return try {
            firestore.collection("initiatives")
                .document(id)
                .delete()
                .await()

            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed deleting initiative")
        }
    }

    override suspend fun getInitiativesByStatus(status: InitiativeStatus): Resource<List<Initiative>> {
        return try {
            val snapshot = firestore.collection("initiatives")
                .whereEqualTo("status", status.name)
                .get()
                .await()

            val initiatives = snapshot.documents.map { document ->
                document.toInitiative()
            }
            Resource.Success(initiatives)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed gathering initiatives")
        }
    }

    private fun com.google.firebase.firestore.DocumentSnapshot.toInitiative(): Initiative {
        val startDate = getTimestamp("startDate")?.toDate() ?: Date()
        val endDate = getTimestamp("endDate")?.toDate() ?: Date()

        return Initiative(
            id = getString("id") ?: "",
            title = getString("title") ?: "",
            description = getString("description") ?: "",
            category = InitiativeCategory.valueOf(getString("category") ?: "FOOD"),
            startDate = startDate,
            endDate = endDate,
            coordinatorId = getString("coordinatorId") ?: "",
            executorId = getString("executorId") ?: "",
            createdAt = getTimestamp("createdAt")?.toDate() ?: Date(),
            createdBy = getString("createdBy") ?: "",
            status = Date().time
                .let { time ->
                    when {
                        time > endDate.time -> InitiativeStatus.Finished
                        time < startDate.time -> InitiativeStatus.ToBeMade
                        else -> InitiativeStatus.Running
                    }
                }
        )
    }
}