package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.create

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.domain.model.InitiativeCategory
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.feature.dashboard.domain.model.UserRole
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.InitiativeRepository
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
    savedStateHandle: SavedStateHandle
) : ViewModel() {


    private val initiativeId: String? = savedStateHandle["initiativeId"]

    val isEditMode: Boolean = !initiativeId.isNullOrBlank()

    private val _initiativeState = MutableStateFlow(Initiative())
    val initiativeState: StateFlow<Initiative> = _initiativeState.asStateFlow()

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

        if (isEditMode) {
            initiativeId?.let { loadInitiativeData(it) }
        }
    }


    private fun loadInitiativeData(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = initiativeRepository.getInitiativeById(id)) {
                is Resource.Success -> {
                    _initiativeState.value = result.data ?: Initiative()
                }
                is Resource.Error -> {
                    _errorMessage.value = result.message ?: "فشل في تحميل بيانات المبادرة"
                }
                Resource.Loading -> {}
            }
            _isLoading.value = false
        }
    }

    private suspend fun loadUsersByRole(
        role: UserRole,
        onUsersLoaded: (List<User>) -> Unit,
        onSelectFirst: (User) -> Unit
    ) {
        when (val result = userRepository.getUsersByRole(role)) {
            is Resource.Success -> {
                val list = result.data ?: emptyList()
                onUsersLoaded(list)
                if (!isEditMode && list.isNotEmpty() && _initiativeState.value.coordinatorId.isBlank()) {
                    onSelectFirst(list.first())
                }
            }
            is Resource.Error -> _errorMessage.value = result.message
            Resource.Loading -> TODO()
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                loadUsersByRole(UserRole.COORDINATOR, { _coordinators.value = it }) { user ->
                    if (_initiativeState.value.coordinatorId.isBlank()) updateCoordinator(user)
                }

                loadUsersByRole(UserRole.EXECUTER, { _executors.value = it }) { user ->
                    if (_initiativeState.value.executorId.isBlank()) updateExecutor(user)
                }
            } catch (e: Exception) {
                _errorMessage.value = "فشل في تحميل المستخدمين: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun updateState(transform: (Initiative) -> Initiative) {
        _initiativeState.update(transform)
    }

    fun updateTitle(title: String) = updateState { it.copy(title = title) }
    fun updateDescription(description: String) = updateState { it.copy(description = description) }
    fun updateCategory(category: InitiativeCategory) = updateState { it.copy(category = category) }
    fun updateStartDate(date: Date) = updateState { it.copy(startDate = date) }
    fun updateEndDate(date: Date) = updateState { it.copy(endDate = date) }
    fun updateCoordinator(user: User) = updateState {
        it.copy(coordinatorId = user.uid, coordinatorName = user.fullName)
    }
    fun updateExecutor(user: User) = updateState {
        it.copy(executorId = user.uid, executorName = user.fullName)
    }

    fun clearMessages() {
        _errorMessage.value = null
        _successMessage.value = null
    }

    fun isFormValid(initiative: Initiative): Boolean {
        return initiative.title.isNotBlank() &&
                initiative.description.isNotBlank() &&
                initiative.startDate != null &&
                initiative.endDate != null &&
                initiative.coordinatorId.isNotBlank() &&
                initiative.executorId.isNotBlank() &&
                (initiative.endDate.after(initiative.startDate) || initiative.endDate == initiative.startDate)
    }




    fun saveInitiative(onSuccess: () -> Unit, onError: (String) -> Unit) {
        val initiativeToSave = _initiativeState.value

        viewModelScope.launch {
            _isLoading.value = true
            clearMessages()


            val operation: suspend (Initiative) -> Resource<*> =
                if (isEditMode) {
                    { initiativeRepository.updateInitiative(it) }
                } else {
                    { initiativeRepository.addInitiative(it) }
                }

            val successMsg = if (isEditMode) "تم تحديث المبادرة بنجاح" else "تم إنشاء المبادرة بنجاح"

            runCatching {
                operation(initiativeToSave)
            }.onSuccess { result ->
                when (result) {
                    is Resource.Success -> {
                        _successMessage.value = successMsg
                        if (!isEditMode) resetForm()
                        onSuccess()
                    }
                    is Resource.Error -> {
                        val msg = result.message ?: "فشل في حفظ المبادرة"
                        _errorMessage.value = msg
                        onError(msg)
                    }
                    Resource.Loading -> {}
                }
            }.onFailure { e ->
                val msg = "حدث خطأ غير متوقع: ${e.message}"
                _errorMessage.value = msg
                onError(msg)
            }

            _isLoading.value = false
        }
    }


    private fun resetForm() {
        _initiativeState.value = Initiative()
    }
}
