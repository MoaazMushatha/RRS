package com.ref.rrs.feature.initiative.domain.repository

import com.ref.rrs.feature.initiative.domain.model.User

interface UserRepository {

    suspend fun getUser(id: String): User
}