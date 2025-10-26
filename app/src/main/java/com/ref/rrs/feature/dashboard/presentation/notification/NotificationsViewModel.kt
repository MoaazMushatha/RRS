package com.ref.rrs.feature.dashboard.presentation.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.ref.rrs.feature.dashboard.domain.model.Notification
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.NotificationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotificationsViewModel @Inject constructor(
    private val notificationRepository: NotificationRepository,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _notifications = MutableStateFlow<List<Notification>>(emptyList())
    val notifications: StateFlow<List<Notification>> = _notifications.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val currentUserId: String?
        get() = auth.currentUser?.uid

    init {
        loadNotifications()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            val userId = currentUserId
            if (userId == null) {
                _errorMessage.value = "يجب تسجيل الدخول أولاً"
                return@launch
            }

            _isLoading.value = true
            try {
                val notificationsList = notificationRepository.getNotifications(userId)
                _notifications.value = notificationsList.sortedByDescending { it.createdAt }
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "فشل في تحميل الإشعارات: ${e.message}"
            }
            _isLoading.value = false
        }
    }

    fun markAsRead(notificationId: String) {
        viewModelScope.launch {
            val userId = currentUserId ?: return@launch
            try {
                notificationRepository.markAsRead(userId, notificationId)
                // Update local state
                _notifications.update { list ->
                    list.map { notif ->
                        if (notif.id == notificationId) notif.copy(isRead = true) else notif
                    }
                }
            } catch (e: Exception) {
                _errorMessage.value = "فشل في تحديث الإشعار"
            }
        }
    }

    fun markAllAsRead() {
        viewModelScope.launch {
            val userId = currentUserId ?: return@launch
            try {
                val unreadNotifications = _notifications.value.filter { !it.isRead }
                unreadNotifications.forEach { notification ->
                    notificationRepository.markAsRead(userId, notification.id)
                }
                // Update local state
                _notifications.update { list ->
                    list.map { it.copy(isRead = true) }
                }
            } catch (e: Exception) {
                _errorMessage.value = "فشل في تحديث الإشعارات"
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}