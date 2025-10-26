package com.ref.rrs.feature.dashboard.presentation.add_user_screen


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.feature.dashboard.domain.model.UserRole
import com.ref.rrs.feature.dashboard.presentation.add_user_screen.data.UserRepository
import com.ref.rrs.feature.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import javax.inject.Inject


@HiltViewModel
class AddUserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _userState = MutableStateFlow(User())
    val userState: StateFlow<User> = _userState.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()


    fun updateFullName(name: String) = _userState.update { it.copy(fullName = name) }
    fun updateRole(role: UserRole) = _userState.update { it.copy(role = role) }
    fun updateAddress(address: String) = _userState.update { it.copy(address = address) }
    fun updatePhone(phone: String) = _userState.update { it.copy(phone = phone) }
    fun updatePhoneAlt(phoneAlt: String) = _userState.update { it.copy(phoneAlt = phoneAlt) }
    fun updateEmail(email: String) = _userState.update { it.copy(email = email) }
    fun updatePassword(password: String) = _userState.update { it.copy(password = password) }

    fun clearError() {
        _errorMessage.value = null
    }


    fun isFormValid(user: User): Boolean {
        return user.fullName.isNotBlank() &&
                user.address.isNotBlank() &&
                user.phone.isNotBlank() &&
                user.email.isNotBlank() &&
                user.password.length >= 6 &&
                android.util.Patterns.EMAIL_ADDRESS.matcher(user.email).matches()
    }

    private fun validateAndGetErrorMessage(user: User): String? {
        if (user.fullName.isBlank()) return "Full Name is required."
        if (user.address.isBlank()) return "Address is required."
        if (user.phone.isBlank()) return "Phone Number is required."
        if (user.email.isBlank()) return "Email is required."
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(user.email).matches()) return "Invalid email format."
        if (user.password.length < 6) return "Password must be at least 6 characters."
        return null
    }

    fun addUser(onSuccess: () -> Unit, onError: (String) -> Unit) {
        val user = _userState.value


        val validationError = validateAndGetErrorMessage(user)
        if (validationError != null) {
            onError(validationError)
            return
        }

        viewModelScope.launch {
            _isLoading.value = true

            when (val result = userRepository.addUser(user)) {

                is Resource.Success -> {
                    Log.d("AddUserViewModel", "User creation succeeded: ${result.data}") // ⭐️ إضافة Log هنا
                    _userState.value = User()
                    onSuccess()
                }

                is Resource.Error -> {
                    val message = result.message
                    _errorMessage.value = message
                    onError(message)
                }

                is Resource.Loading -> {

                }
            }
            _isLoading.value = false
        }
    }}