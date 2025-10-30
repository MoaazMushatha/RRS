package com.ref.rrs.feature.authentication.domain

data class User(
    val fullName: String,
    val role: UserRole,
    val address: String,
    val phone: String,
    val phoneAlt: String,
    val email: String,
    val password: String,
    val isActive: Boolean
)

enum class UserRole {
    ADMIN,
    COORDINATOR,
    EXECUTOR
}