package com.ref.rrs.feature.notifications.data.repository

import android.app.Application
import android.content.Context

class SharedPrefsRepositoryImpl(
    private val app: Application
) : SharedPrefsRepository {
    override fun getCurrentUserId(): String {
        return app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .getString("currentUserId", "") ?: ""
    }
}