package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository



import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.Timestamp
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeCategory
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.utils.Resource

import kotlinx.coroutines.tasks.await
import java.util.Date
import javax.inject.Inject
import java.util.*

class InitiativeRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : InitiativeRepository {

    override suspend fun addInitiative(initiative: Initiative): Resource<String> {
        return try {
            val documentRef = firestore.collection("initiatives").document()
            val initiativeId = documentRef.id

            val initiativeData = hashMapOf(
                "id" to initiativeId,
                "title" to initiative.title,
                "description" to initiative.description,
                "category" to initiative.category.name,
                "startDate" to Timestamp(initiative.startDate ?: Date()),
                "endDate" to Timestamp(initiative.endDate ?: Date()),
                "coordinatorId" to initiative.coordinatorId,
                "coordinatorName" to initiative.coordinatorName,
                "executorId" to initiative.executorId,
                "executorName" to initiative.executorName,
                "createdAt" to Timestamp(Date()),
                "status" to initiative.status.name
            )

            documentRef.set(initiativeData).await()

            Resource.Success("تم إنشاء المبادرة بنجاح")
        } catch (e: Exception) {
            Resource.Error(e.message ?: "فشل في إنشاء المبادرة")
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
            Resource.Error(e.message ?: "فشل في جلب المبادرات")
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
                Resource.Error("المبادرة غير موجودة")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "فشل في جلب المبادرة")
        }
    }

    override suspend fun updateInitiative(initiative: Initiative): Resource<Unit> {
        return try {
            val initiativeData = hashMapOf(
                "title" to initiative.title,
                "description" to initiative.description,
                "category" to initiative.category.name,
                "startDate" to Timestamp(initiative.startDate ?: Date()),
                "endDate" to Timestamp(initiative.endDate ?: Date()),
                "coordinatorId" to initiative.coordinatorId,
                "coordinatorName" to initiative.coordinatorName,
                "executorId" to initiative.executorId,
                "executorName" to initiative.executorName,
                "status" to initiative.status.name
            )

            firestore.collection("initiatives")
                .document(initiative.id)
                .update(initiativeData as Map<String, Any>)
                .await()

            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "فشل في تحديث المبادرة")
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
            Resource.Error(e.message ?: "فشل في حذف المبادرة")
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
            Resource.Error(e.message ?: "فشل في جلب المبادرات")
        }
    }

    private fun com.google.firebase.firestore.DocumentSnapshot.toInitiative(): Initiative {
        return Initiative(
            id = getString("id") ?: "",
            title = getString("title") ?: "",
            description = getString("description") ?: "",
            category = InitiativeCategory.valueOf(getString("category") ?: "FOOD"),
            startDate = getTimestamp("startDate")?.toDate(),
            endDate = getTimestamp("endDate")?.toDate(),
            coordinatorId = getString("coordinatorId") ?: "",
            coordinatorName = getString("coordinatorName") ?: "",
            executorId = getString("executorId") ?: "",
            executorName = getString("executorName") ?: "",
            createdAt = getTimestamp("createdAt")?.toDate() ?: Date(),
            status = InitiativeStatus.valueOf(getString("status") ?: "TO_BE_MADE")
        )
    }
}