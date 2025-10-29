package com.ref.rrs.feature.profile.data

data class User(
       val fullName: String,
       val email: String,
       val phone: String,
       val phoneAlt: String,
       val role: String,
       val address: String,
       val password: String,
       val imageUrl: String,
       val isActive: Boolean
)