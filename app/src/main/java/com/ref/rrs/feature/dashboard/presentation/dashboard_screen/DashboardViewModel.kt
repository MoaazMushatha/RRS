package com.ref.rrs.feature.dashboard.presentation.dashboard_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.dashboard.domain.model.Initiative
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.InitiativeRepository
import com.ref.rrs.feature.initiative.domain.model.Role
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import com.ref.rrs.feature.profile.SharedPrefsRepository
import com.ref.rrs.feature.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val initiativeRepository: InitiativeRepository,
    sharedPrefsRepository: SharedPrefsRepository,
    userRepository: UserRepository
) : ViewModel() {

    private val _initiatives = MutableStateFlow<List<Initiative>>(emptyList())
    val initiatives: StateFlow<List<Initiative>> = _initiatives.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _isAdmin = MutableStateFlow(false)
    val isAdmin = _isAdmin.asStateFlow()

    init {
        loadInitiatives()
        sharedPrefsRepository.getCurrentUserId()
            .also { id ->
                if(id.isNotBlank()) {
                    viewModelScope.launch {
                        val user = userRepository.getUser(id)
                        _isAdmin.update { user.role == Role.Admin }
                    }
                }
            }
    }

    fun loadInitiatives() {
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = initiativeRepository.getAllInitiatives()) {
                is Resource.Success -> _initiatives.value = result.data
                is Resource.Error -> _errorMessage.value = result.message
                Resource.Loading -> Unit
            }
            _isLoading.value = false
        }
    }

    fun deleteInitiative(initiative: Initiative) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {

                val result = initiativeRepository.deleteInitiative(initiative.id)

                if (result is Resource.Success) {
                    _initiatives.update { currentList ->
                        currentList.filter { it.id != initiative.id }
                    }
                    // loadInitiatives()
                } else if (result is Resource.Error) {
                    _errorMessage.value = result.message
                }
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "فشل في الحذف"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
