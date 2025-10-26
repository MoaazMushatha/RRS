package com.ref.rrs.feature.initiative.data.repository

import android.app.Application
import android.content.Context
import com.ref.rrs.feature.initiative.domain.repository.SharedPrefsRepository

class SharedPrefsRepositoryImpl(
    private val app: Application
) : SharedPrefsRepository {

    override fun getCurrentUserId(): String {
        return app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .getString("currentUserId", "") ?: ""
    }
}