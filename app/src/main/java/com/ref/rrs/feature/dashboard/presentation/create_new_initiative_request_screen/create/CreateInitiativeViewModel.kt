package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.create

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeCategory
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.dashboard.domain.model.Notification
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.feature.dashboard.domain.model.UserRole
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.InitiativeRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.NotificationRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.UserRepository
import com.ref.rrs.feature.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class CreateInitiativeViewModel @Inject constructor(
    private val initiativeRepository: InitiativeRepository,
    private val userRepository: UserRepository,
    private val notificationRepository: NotificationRepository,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val initiativeId: String? = savedStateHandle["initiativeId"]
    val isEditMode = !initiativeId.isNullOrBlank()

    private val _initiativeState = MutableStateFlow(
        Initiative(
            id = "",
            title = "",
            description = "",
            category = InitiativeCategory.FOOD,
            startDate = Date(),
            endDate = Date(),
            coordinatorId = "",
            executorId = "",
            createdBy = "",
            createdAt = Date(),
            status = InitiativeStatus.ToBeMade
        )
    )
    val initiativeState: StateFlow<Initiative> = _initiativeState.asStateFlow()

    private var _oldInitiative: Initiative? = null

    private val _coordinators = MutableStateFlow<List<User>>(emptyList())
    val coordinators: StateFlow<List<User>> = _coordinators.asStateFlow()

    private val _executors = MutableStateFlow<List<User>>(emptyList())
    val executors: StateFlow<List<User>> = _executors.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage.asStateFlow()

    init {
        loadUsers()
        if (isEditMode) initiativeId?.let { loadInitiativeData(it) }
    }

    private fun loadInitiativeData(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = initiativeRepository.getInitiativeById(id)) {
                is Resource.Success -> {
                    result.data.let {
                        _initiativeState.value = it
                        _oldInitiative = it.copy()
                    }
                }

                is Resource.Error -> _errorMessage.value = result.message
                else -> {}
            }
            _isLoading.value = false
        }
    }

    private suspend fun loadUsersByRole(role: UserRole, callback: (List<User>) -> Unit) {
        when (val result = userRepository.getUsersByRole(role)) {
            is Resource.Success -> callback(result.data)
            is Resource.Error -> _errorMessage.value = result.message
            else -> {}
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            loadUsersByRole(UserRole.COORDINATOR) { _coordinators.value = it }
            loadUsersByRole(UserRole.EXECUTOR) { _executors.value = it }
        }
    }

    private fun updateState(transform: (Initiative) -> Initiative) {
        _initiativeState.update(transform)
    }

    fun updateTitle(t: String) = updateState { it.copy(title = t) }
    fun updateDescription(d: String) = updateState { it.copy(description = d) }
    fun updateCoordinator(u: User) = updateState { it.copy(coordinatorId = u.uid) }
    fun updateExecutor(u: User) = updateState { it.copy(executorId = u.uid) }
    fun updateCategory(c: InitiativeCategory) = updateState { it.copy(category = c) }
    fun updateStartDate(d: Date) = updateState { it.copy(startDate = d) }
    fun updateEndDate(d: Date) = updateState { it.copy(endDate = d) }

    fun clearMessages() {
        _errorMessage.value = null
        _successMessage.value = null
    }

    fun saveInitiative(onSuccess: () -> Unit, onError: (String) -> Unit) {
        val newInitiative = _initiativeState.value

        if (!isFormValid(newInitiative)) {
            onError("يجب تعبئة جميع الحقول بشكل صحيح")
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            clearMessages()

            // توليد ID جديد للمبادرات الجديدة
            val initiativeToSave = if (!isEditMode && newInitiative.id.isBlank()) {
                newInitiative.copy(id = generateInitiativeId())
            } else {
                newInitiative
            }

            val result = if (isEditMode) {
                initiativeRepository.updateInitiative(initiativeToSave)
            } else {
                initiativeRepository.addInitiative(initiativeToSave)
            }

            when (result) {
                is Resource.Success -> {
                    if (isEditMode && _oldInitiative != null) {
                        checkAndSendNotifications(_oldInitiative!!, initiativeToSave)
                    } else {
                        sendNotificationsOnCreate(initiativeToSave)
                    }

                    _successMessage.value =
                        if (isEditMode) "تم تحديث المبادرة بنجاح"
                        else "تم إنشاء المبادرة بنجاح"

                    if (!isEditMode) resetForm()
                    onSuccess()
                }

                is Resource.Error -> {
                    val msg = result.message ?: "فشل في حفظ المبادرة"
                    _errorMessage.value = msg
                    onError(msg)
                }

                else -> {}
            }
            _isLoading.value = false
        }
    }

    private fun sendNotificationsOnCreate(initiative: Initiative) {
        viewModelScope.launch {
            sendNotificationToUser(initiative.coordinatorId, initiative, "Coordinator")
            sendNotificationToUser(initiative.executorId, initiative, "Executor")
        }
    }


    private fun checkAndSendNotifications(old: Initiative, new: Initiative) {
        viewModelScope.launch {


            if (new.id.isBlank()) {
                Log.e("Notifications", "Initiative ID is empty, cannot send notifications")
                return@launch
            }

            Log.d("Notifications", "Checking notifications for initiative: ${new.id}")
            Log.d(
                "Notifications",
                "Old coordinator: ${old.coordinatorId}, New coordinator: ${new.coordinatorId}"
            )
            Log.d(
                "Notifications",
                "Old executor: ${old.executorId}, New executor: ${new.executorId}"
            )

            val notificationResults = mutableListOf<Resource<Unit>>()

            if (old.coordinatorId != new.coordinatorId) {
                if (old.coordinatorId.isNotBlank()) {
                    // توضيح هيم صغير للدوال الي عملناهم Abood
                    // إلغاء إشعارات المنسق القديم
                    val revokeResult =
                        notificationRepository.revokeNotificationsForInitiativeAndRole(
                            userId = old.coordinatorId,
                            initiativeId = new.id,
                            role = "Coordinator",
                            revokeReason = "You have been replaced by another coordinator."
                        )
                    notificationResults.add(revokeResult)

                    // إرسال إشعار إلغاء للمنسق القديم
                    val cancelNotif = Notification(
                        id = "",
                        initiativeId = new.id,
                        title = "Your appointment as a coordinator has been cancelled.",
                        body = "You are no longer a coordinator of the initiative: ${new.title}",
                        role = "Coordinator",
                        isRead = false,
                        isActive = false
                    )
                    val cancelResult =
                        notificationRepository.addNotification(old.coordinatorId, cancelNotif)
                    notificationResults.add(cancelResult)
                }

                if (new.coordinatorId.isNotBlank()) {
                    val newCoordinatorResult =
                        sendNotificationToUser(new.coordinatorId, new, "Coordinator")
                    notificationResults.add(newCoordinatorResult)
                }
            }

            // 2) Executor تغيير
            if (old.executorId != new.executorId) {
                if (old.executorId.isNotBlank()) {
                    val revokeResult =
                        notificationRepository.revokeNotificationsForInitiativeAndRole(
                            userId = old.executorId,
                            initiativeId = new.id,
                            role = "Executor",
                            revokeReason = "You have been replaced by another outlet."
                        )
                    notificationResults.add(revokeResult)

                    val cancelNotif = Notification(
                        id = "",
                        initiativeId = new.id,
                        title = "Your appointment as executor has been revoked.",
                        body = "You are no longer implementing the initiative: ${new.title}",
                        role = "Executor",
                        isRead = false,
                        isActive = false
                    )
                    val cancelResult =
                        notificationRepository.addNotification(old.executorId, cancelNotif)
                    notificationResults.add(cancelResult)
                }

                if (new.executorId.isNotBlank()) {
                    val newExecutorResult = sendNotificationToUser(new.executorId, new, "Executor")
                    notificationResults.add(newExecutorResult)
                }
            }

            if (old.coordinatorId == new.coordinatorId && old.executorId == new.executorId) {
                val updateResult = sendUpdateNotification(new)
                notificationResults.addAll(updateResult)
            }

        }
    }

    private suspend fun sendUpdateNotification(new: Initiative): List<Resource<Unit>> {
        val results = mutableListOf<Resource<Unit>>()

        if (new.coordinatorId.isNotBlank()) {
            val updateNotif = Notification(
                id = "",
                initiativeId = new.id,
                title = "The initiative has been updated.",
                body = "Initiative information updated: ${new.title}",
                role = "Coordinator",
                isRead = false
            )
            val result = notificationRepository.addNotification(new.coordinatorId, updateNotif)
            results.add(result)
        }

        // إرسال إشعار تحديث للمنفذ
        if (new.executorId.isNotBlank()) {
            val updateNotif = Notification(
                id = "",
                initiativeId = new.id,
                title = "The initiative has been updated.",
                body = "Initiative information updated: ${new.title}",
                role = "Coordinator",
                isRead = false
            )
            val result = notificationRepository.addNotification(new.executorId, updateNotif)
            results.add(result)
        }

        return results
    }


    private suspend fun sendNotificationToUser(
        userId: String,
        initiative: Initiative,
        role: String
    ): Resource<Unit> {
        return try {
            Log.d("Notifications", "محاولة إرسال إشعار إلى: $userId, الدور: $role")

            val notification = Notification(
                id = "",
                initiativeId = initiative.id,
                title = "You have been appointed to an initiative.",
                body = "You have become $role in: ${initiative.title}",
                role = role,
                isRead = false
            )

            val result = notificationRepository.addNotification(userId, notification)

            when (result) {
                is Resource.Success -> {
                    Log.d("Notifications", " تم إرسال الإشعار بنجاح إلى: $userId")
                }

                is Resource.Error -> {
                    Log.e("Notifications", " فشل إرسال الإشعار إلى: $userId - ${result.message}")
                }

                else -> {}
            }

            result
        } catch (e: Exception) {
            Log.e("Notifications", " خطأ غير متوقع في إرسال الإشعار: ${e.message}")
            Resource.Error(e.message ?: "خطأ غير متوقع")
        }
    }


    fun isFormValid(i: Initiative): Boolean {
        return i.title.isNotBlank() &&
                i.description.isNotBlank() &&
                i.startDate != null &&
                i.endDate != null &&
                i.coordinatorId.isNotBlank() &&
                i.executorId.isNotBlank() &&
                !i.endDate.before(i.startDate)
    }

    private fun resetForm() {
        _initiativeState.value = Initiative(
            id = "",
            title = "",
            description = "",
            category = InitiativeCategory.FOOD,
            startDate = Date(),
            endDate = Date(),
            coordinatorId = "",
            executorId = "",
            createdBy = "",
            createdAt = Date(),
            status = InitiativeStatus.ToBeMade
        )
    }

    private fun generateInitiativeId(): String {
        return "initiative_${System.currentTimeMillis()}_${(1000..9999).random()}"
    }
}
