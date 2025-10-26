package com.ref.rrs.feature.profile.data

import java.util.Date


data class User(
       val uid: String = "",
       val fullName: String = "",
       val email: String = "",
       val phone: String = "",
       val phoneAlt: String = "",
       val role: String = "",
       val address: String = "",
       val password: String = "",
       val profileImageUrl: String? = null,
       val emailVerified: Boolean = false,
       val isActive: Boolean = true,
       val createdAt: Date? = null,
       val updatedAt: Date? = null
)
