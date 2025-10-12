package com.ref.rrs.feature.dashboard.domain.model

enum class UserRole {
    ADMIN,
    COORDINATOR,
    EXECUTER,
}

data class User(
    val uid: String = "",
    val fullName: String = "",
    val role: UserRole = UserRole.EXECUTER,
    val address: String = "",
    val phone: String = "",
    val phoneAlt: String = "",
    val email: String = "",
    val password: String = "",
    val isActive: Boolean = true

)