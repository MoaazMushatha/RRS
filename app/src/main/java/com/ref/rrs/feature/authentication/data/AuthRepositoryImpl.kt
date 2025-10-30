package com.ref.rrs.feature.authentication.data

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.firestore
import com.ref.rrs.feature.authentication.domain.Resource
import com.ref.rrs.feature.authentication.domain.User
import com.ref.rrs.feature.authentication.domain.UserRole
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Source

@Singleton
class AuthRepositoryImpl(
    private val firestore: FirebaseFirestore,
    private val app: Application
) : AuthRepository {

    override suspend fun login(
        identifier: String,
        password: String
    ): Resource<Unit> {
        return try {
            val isEmail = identifier.contains("@")
            val userEmail = if (isEmail) {
                identifier
            } else {
                getUserEmailByPhone(identifier) ?: return Resource.Error("User not found")
            }
            val userIds = firestore.collection("users")
                .whereEqualTo("email", userEmail)
                .limit(1)
                .get()
                .await()
            if(userIds.isEmpty) {
                Resource.Error("Login failed")
            } else {
                app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
                    .edit {
                        putString("currentUserId", userIds.documents[0].id)
                    }
                Resource.Success(Unit)
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Login failed")
        }
    }

    private suspend fun getUserEmailByPhone(phone: String): String? {
        return try {
            val snapshot = Firebase.firestore.collection("users")
                .whereEqualTo("phone", phone)
                .limit(1)
                .get()
                .await()

            if (!snapshot.isEmpty) {
                snapshot.documents[0].getString("email")
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun logout() {
        app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .edit {
                remove("currentUserId")
            }
    }

    override suspend fun getCurrentUser(): User? {
        app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .getString("currentUserId", "")?.let { id ->
                if(id.isNotBlank()) {
                    return firestore.collection("users")
                        .document(id)
                        .get()
                        .await()
                        .toUser()
                }
            }
        return null
    }

    private suspend fun getUserById(userId: String): User? {
        return try {
            val document = Firebase.firestore.collection("users")
                .document(userId)
                .get()
                .await()

            if (document.exists()) {
                document.toUser()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun DocumentSnapshot.toUser(): User {
        return User(
            fullName = getString("fullName")!!,
            role = UserRole.valueOf(getString("role")!!),
            address = getString("address")!!,
            phone = getString("phone")!!,
            phoneAlt = getString("phoneAlt")!!,
            email = getString("email")!!,
            password = getString("password")!!,
            isActive = getBoolean("isActive")!!
        )
    }

    override suspend fun isLoggedIn(): Boolean {
        return app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .getString("currentUserId", "")?.let { id ->
                if(id.isBlank())
                    false
                true
            } ?: false
    }
}