package com.ref.rrs.feature.authentication.data

import com.ref.rrs.feature.authentication.domain.Resource
import com.ref.rrs.feature.authentication.domain.User


interface AuthRepository {
    suspend fun login(identifier: String, password: String, rememberMe: Boolean): Resource<Unit>
    suspend fun logout()
    suspend fun getCurrentUser(): User?
    suspend fun isLoggedIn(): Boolean
}