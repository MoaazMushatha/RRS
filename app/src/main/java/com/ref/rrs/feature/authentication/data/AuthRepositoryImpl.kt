package com.ref.rrs.feature.authentication.data

import android.app.Application
import android.content.Context
import androidx.core.content.edit
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.ref.rrs.feature.authentication.domain.Resource
import com.ref.rrs.feature.authentication.domain.User
import com.ref.rrs.feature.authentication.domain.UserRole
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val app: Application
) : AuthRepository {

    private val usersCollection = firestore.collection("users")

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
            val querySnapshot = usersCollection
                .whereEqualTo("email", userEmail)
                .limit(1)
                .get()
                .await()
            if (querySnapshot.isEmpty) {
                return Resource.Error("User not found")
            }
            val document = querySnapshot.documents[0]
            val storedPassword = document.getString("password")
            if (storedPassword != password) {
                return Resource.Error("Incorrect password")
            }
            val isActive = document.getBoolean("isActive") ?: false
            if (!isActive) {
                return Resource.Error("Account is deactivated")
            }
            app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
                .edit {
                    putString("currentUserId", document.id)
                }
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Login failed")
        }
    }

    private suspend fun getUserEmailByPhone(phone: String): String? {
        return try {
            val snapshot = usersCollection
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
        val id = app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .getString("currentUserId", null)
        if (id.isNullOrBlank()) return null
        return try {
            val document = usersCollection
                .document(id)
                .get()
                .await()
            if (document.exists()) {
                document.toUser()
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun DocumentSnapshot.toUser(): User {
        return User(
            fullName = getString("fullName") ?: "",
            role = try {
                UserRole.valueOf(getString("role") ?: "EXECUTOR")
            } catch (_: IllegalArgumentException) {
                UserRole.EXECUTOR
            },
            address = getString("address") ?: "",
            phone = getString("phone") ?: "",
            phoneAlt = getString("phoneAlt") ?: "",
            email = getString("email") ?: "",
            password = getString("password") ?: "",
            isActive = getBoolean("isActive") ?: false
        )
    }

    override suspend fun isLoggedIn(): Boolean {
        val id = app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .getString("currentUserId", null)
        return !id.isNullOrBlank()
    }
}
