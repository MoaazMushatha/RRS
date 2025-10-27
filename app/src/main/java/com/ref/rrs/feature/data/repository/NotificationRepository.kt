package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository

import com.ref.rrs.feature.dashboard.domain.model.Notification
import com.ref.rrs.feature.utils.Resource


interface NotificationRepository {
    suspend fun addNotification(userId: String, notification: Notification): Resource<Unit>
    suspend fun getNotifications(userId: String): List<Notification>
    suspend fun updateReadState(
        userId: String, notificationId: String, newState: Boolean,
    )

    suspend fun revokeNotificationsForInitiativeAndRole(
        userId: String,
        initiativeId: String,
        role: String,
        revokeReason: String? = null,
    ): Resource<Unit>

    suspend fun findActiveNotificationsForInitiativeAndRole(
        userId: String,
        initiativeId: String,
        role: String,
    ): List<Notification>
}
