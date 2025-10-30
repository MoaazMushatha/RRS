package com.ref.rrs.feature.initiative.domain.model

data class User(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val phoneAlt: String,
    val role: Role,
    val address: String,
    val imageUrl: String
)

enum class Role {
    Admin,
    Coordinator,
    Executor
}