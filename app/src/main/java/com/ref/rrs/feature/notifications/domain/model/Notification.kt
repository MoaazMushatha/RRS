package com.ref.rrs.feature.notifications.domain.model

data class Notification(
    val id: String = "",
    val initiativeId: String = "",
    val title: String = "",
    val body: String = "",
    val role: String = "",
    val isRead: Boolean = false,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
