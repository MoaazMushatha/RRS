package com.ref.rrs.feature.profile

import android.app.Application
import android.content.Context
import androidx.core.content.edit

class SharedPrefsRepositoryImpl(
    private val app: Application
) : SharedPrefsRepository {

    override fun getCurrentUserId(): String {
        return app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .getString("currentUserId", "") ?: ""
    }

    override fun deleteCurrentUserId() {
        app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .edit {
                remove("currentUserId")
            }
    }
}