package com.ref.rrs.feature.profile

import android.net.Uri
import android.util.Log
import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.ref.rrs.feature.utils.Resource
import com.ref.rrs.feature.profile.data.User
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class ProfileUiState(
    val user: User = User(),
    val currentImageUri: Uri? = null,
    val isEditing: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val saveSuccess: Boolean = false,
    val passwordVisible: Boolean = false,
    val originalUser: User = User(),
)


@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: ProfileRepository,
    private val auth: FirebaseAuth,
    private val sharedPrefsRepository: SharedPrefsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private val currentUserId: String?

    get() = auth.currentUser?.uid

    init {
        fetchUserProfile()
    }


    fun fetchUserProfile() {
        val uid = currentUserId ?: return
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            when (val result = repository.getUserProfile(uid)) {
                is Resource.Success -> {
                    Log.d("ProfileVM", " User data loaded: ${result.data.fullName}")
                    Log.d("ProfileVM", " Email: ${result.data.email}")
                    Log.d("ProfileVM", " Phone: ${result.data.phone}")
                    Log.d("ProfileVM", " PhoneAlt: ${result.data.phoneAlt}")
                    Log.d("ProfileVM", " Address: ${result.data.address}")

                    _uiState.update {
                        it.copy(
                            user = result.data!!,
                            isLoading = false,
                            currentImageUri = result.data.profileImageUrl?.let(Uri::parse)
                        )
                    }
                }
                is Resource.Error -> {
                    Log.e("ProfileVM", " Error: ${result.exception}")
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = result.exception.toString())
                    }
                }
                else -> {}
            }
        }
    }

    fun updateField(field: String, value: String) {
        _uiState.update { state ->
            val user = when (field) {
                "fullName" -> state.user.copy(fullName = value)
                "email" -> state.user.copy(email = value)
                "phone" -> state.user.copy(phone = value)
                "phoneAlt" -> state.user.copy(phoneAlt = value)
                "address" -> state.user.copy(address = value)
                else -> state.user
            }
            state.copy(user = user)
        }
    }

    fun setEditing(isEditing: Boolean) {
        _uiState.update { state ->
            if (isEditing) {
                state.copy(isEditing = true, originalUser = state.user.copy())
            } else {
                state.copy(isEditing = false)
            }
        }
    }

    fun updateImageUri(uri: Uri?) {
        _uiState.update { it.copy(currentImageUri = uri) }
    }

    fun togglePasswordVisibility() {
        _uiState.update { it.copy(passwordVisible = !it.passwordVisible) }
    }

    fun saveProfile() {


        val uid = currentUserId ?: return


        if (!validateUserData(_uiState.value.user)) {
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            var imageUrl = _uiState.value.user.profileImageUrl
            val selectedUri = _uiState.value.currentImageUri

            // Upload new image if changed
            if (selectedUri != null && selectedUri.toString() != imageUrl) {
                when (val uploadResult = repository.uploadProfilePicture(selectedUri, uid)) {
                    is Resource.Success -> imageUrl = uploadResult.data
                    is Resource.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = uploadResult.exception.toString()
                            )
                        }
                        return@launch
                    }

                    else -> {}
                }
            }

            val updatedUser = _uiState.value.user.copy(profileImageUrl = imageUrl)
            when (val result = repository.updateUserProfile(updatedUser)) {
                is Resource.Success -> _uiState.update {
                    it.copy(isLoading = false, isEditing = false, saveSuccess = true)
                }

                is Resource.Error -> _uiState.update {
                    it.copy(isLoading = false, errorMessage = result.exception.toString())
                }

                else -> {}
            }
        }
    }

    fun logout(onLogout: () -> Unit) {
        repository.logout()
        sharedPrefsRepository.deleteCurrentUserId()
        onLogout()
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null, saveSuccess = false) }
    }

    private fun validateUserData(user: User): Boolean {
        return when {
            user.fullName.isBlank() -> {
                _uiState.update { it.copy(errorMessage = "Full name is required") }
                false
            }

            user.email.isBlank() -> {
                _uiState.update { it.copy(errorMessage = "Email is required") }
                false
            }

            !Patterns.EMAIL_ADDRESS.matcher(user.email).matches() -> {
                _uiState.update { it.copy(errorMessage = "Invalid email format") }
                false
            }

            else -> true
        }
    }

    fun resetToOriginal() {
        fetchUserProfile()
        _uiState.update { it.copy(isEditing = false, currentImageUri = null) }
    }
}