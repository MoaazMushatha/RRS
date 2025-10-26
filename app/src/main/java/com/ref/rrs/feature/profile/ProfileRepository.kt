package com.ref.rrs.feature.profile

import android.net.Uri
import com.ref.rrs.feature.utils.Resource
import com.ref.rrs.feature.profile.data.User


interface ProfileRepository {

    suspend fun getUserProfile(userId: String): Resource<User>

    suspend fun updateUserProfile(user: User): Resource<Unit>

    suspend fun uploadProfilePicture(uri: Uri, userId: String): Resource<String>

    fun logout()
}