package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository

import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.feature.dashboard.domain.model.UserRole
import com.ref.rrs.feature.utils.Resource

interface UserRepository {

    suspend fun getUsersByRole(role: UserRole): Resource<List<User>>

}