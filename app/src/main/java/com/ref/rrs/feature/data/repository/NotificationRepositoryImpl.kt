package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.ref.rrs.feature.dashboard.domain.model.Notification
import com.ref.rrs.feature.utils.Resource
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class NotificationRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : NotificationRepository {

    override suspend fun addNotification(userId: String, notification: Notification): Resource<Unit> {
        return try {
            val docRef = firestore.collection("users")
                .document(userId)
                .collection("notifications")
                .document()
            val notifWithId = notification.copy(id = docRef.id)
            docRef.set(notifWithId).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "فشل في إرسال الإشعار")
        }
    }

    override suspend fun getNotifications(userId: String): List<Notification> {
        val snapshot = firestore.collection("users")
            .document(userId)
            .collection("notifications")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .get()
            .await()
        return snapshot.toObjects(Notification::class.java)
    }
    override suspend fun updateReadState(
        userId: String,
        notificationId: String,
        newState: Boolean
    ) {
        firestore.collection("users")
            .document(userId)
            .collection("notifications")
            .document(notificationId)
            .update("isRead", newState)
            .await()
    }


    override suspend fun findActiveNotificationsForInitiativeAndRole(
        userId: String,
        initiativeId: String,
        role: String
    ): List<Notification> {
        val snapshot = firestore.collection("users")
            .document(userId)
            .collection("notifications")
            .whereEqualTo("initiativeId", initiativeId)
            .whereEqualTo("role", role)
            .whereEqualTo("isActive", true)
            .get()
            .await()
        return snapshot.toObjects(Notification::class.java)
    }
    override suspend fun revokeNotificationsForInitiativeAndRole(
        userId: String,
        initiativeId: String,
        role: String,
        revokeReason: String?
    ): Resource<Unit> {
        return try {
            val coll = firestore.collection("users")
                .document(userId)
                .collection("notifications")

            val snapshot = coll
                .whereEqualTo("initiativeId", initiativeId)
                .whereEqualTo("role", role)
                .whereEqualTo("isActive", true)
                .get()
                .await()

            val batch = firestore.batch()
            snapshot.documents.forEach { doc ->
                val map = mapOf(
                    "isActive" to false,
                    "body" to (doc.getString("body") + (revokeReason?.let { " — $it" } ?: "")),
                    "revokedAt" to com.google.firebase.Timestamp.now()
                )
                batch.update(doc.reference, map)
            }
            batch.commit().await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "فشل في إلغاء الإشعارات")
        }
    }
}
