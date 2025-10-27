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

@Singleton
class AuthRepositoryImpl(
    private val firebaseAuth: FirebaseAuth,
    private val app: Application
) : AuthRepository {

    override suspend fun login(
        identifier: String,
        password: String,
        rememberMe: Boolean
    ): Resource<Unit> {
        return try {
            val isEmail = identifier.contains("@")
            val userEmail = if (isEmail) {
                identifier
            } else {
                getUserEmailByPhone(identifier) ?: return Resource.Error("User not found")
            }
            val authResult = firebaseAuth.signInWithEmailAndPassword(userEmail, password).await()
            if (authResult.user != null) {
                app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
                    .edit {
                        putString("currentUserId", authResult.user!!.uid)
                        if (rememberMe) {
                            putBoolean("remember_me", true)
                        }
                    }
                Resource.Success(Unit)
            } else {
                Resource.Error("Login failed")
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
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun logout() {
        firebaseAuth.signOut()
        app.getSharedPreferences("prefs", Context.MODE_PRIVATE)
            .edit {
                putBoolean(
                    "remember_me",
                    false
                )
            }
    }

    override suspend fun getCurrentUser(): User? {
        return firebaseAuth.currentUser?.let { firebaseUser ->
            getUserById(firebaseUser.uid)
        }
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
            uid = getString("uid") ?: "",
            fullName = getString("fullName") ?: "",
            role = UserRole.valueOf(getString("role") ?: "EXECUTER"),
            address = getString("address") ?: "",
            phone = getString("phone") ?: "",
            phoneAlt = getString("phoneAlt") ?: "",
            email = getString("email") ?: "",
            password = "",
            isActive = getBoolean("isActive") ?: true
        )
    }

    override suspend fun isLoggedIn(): Boolean {
        return firebaseAuth.currentUser != null && app.getSharedPreferences("prefs", Context.MODE_PRIVATE).getBoolean("remember_me", false)
    }
}