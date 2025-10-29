package com.ref.rrs.feature.notifications.presentation.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.ref.rrs.feature.notifications.domain.model.Notification
import com.ref.rrs.feature.notifications.data.repository.NotificationRepository
import com.ref.rrs.feature.notifications.data.repository.SharedPrefsRepository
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
    private val sharedPrefsRepository: SharedPrefsRepository
) : ViewModel() {

    private val _notifications = MutableStateFlow<List<Notification>>(emptyList())
    val notifications: StateFlow<List<Notification>> = _notifications.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadNotifications()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            val userId = sharedPrefsRepository.getCurrentUserId()
            if (userId.isBlank()) {
                _errorMessage.value = "Needs to login first"
                return@launch
            }

            _isLoading.value = true
            try {
                val notificationsList = notificationRepository.getNotifications(userId)
                _notifications.value = notificationsList.sortedByDescending { it.createdAt }
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "Failed loading notifications: ${e.message}"
            }
            _isLoading.value = false
        }
    }

    fun markAsRead(notificationId: String) {
        val userId = sharedPrefsRepository.getCurrentUserId().ifBlank { return }

        viewModelScope.launch {
            try {
                notificationRepository.updateReadState(userId, notificationId, true)
                _notifications.update { list ->
                    list.map { notif ->
                        if (notif.id == notificationId) notif.copy(isRead = true) else notif
                    }
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed updating notification status"
            }
        }
    }

    fun toggleRead(notificationId: String, currentState: Boolean) {
        val userId = sharedPrefsRepository.getCurrentUserId().ifBlank { return }
        viewModelScope.launch {
            try {
                val newState = !currentState
                notificationRepository.updateReadState(userId, notificationId, newState)
                _notifications.update { list ->
                    list.map {
                        if (it.id == notificationId) it.copy(isRead = newState) else it
                    }
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed updating notification status"
            }
        }
    }

    fun markAllAsRead() {
        val userId = sharedPrefsRepository.getCurrentUserId().ifBlank { return }
        viewModelScope.launch {
            try {
                val unread = _notifications.value.filter { !it.isRead }
                unread.forEach { notif ->
                    notificationRepository.updateReadState(userId, notif.id, true)
                }
                _notifications.update { list ->
                    list.map { it.copy(isRead = true) }
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed updating all notifications"
            }
        }
    }


    fun clearError() {
        _errorMessage.value = null
    }
}