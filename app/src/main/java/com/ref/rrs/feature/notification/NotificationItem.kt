package com.ref.rrs.notification

data class NotificationItem(
    val id: Int,
    val image: Int,
    val title: String,
    val description: String,
    val time: String,
    val isRead: Boolean = false
)