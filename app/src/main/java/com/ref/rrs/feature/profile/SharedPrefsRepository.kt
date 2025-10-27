package com.ref.rrs.feature.profile

interface SharedPrefsRepository {

    fun getCurrentUserId(): String

    fun deleteCurrentUserId()
}