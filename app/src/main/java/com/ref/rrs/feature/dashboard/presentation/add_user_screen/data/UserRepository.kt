package com.ref.rrs.feature.dashboard.presentation.add_user_screen.data

import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.auth.UserProfileChangeRequest
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.feature.dashboard.domain.model.UserRole
import com.ref.rrs.feature.utils.Resource
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class UserRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth,
) {

    suspend fun addUser(user: User): Resource<String> {
        return try {

            if (isEmailExists(user.email)) {
                return Resource.Error("Email address is already registered")
            }

            val authResult = auth.createUserWithEmailAndPassword(user.email, user.password).await()
            val userId = authResult.user?.uid ?: throw Exception("Failed to create user account")

            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(user.fullName)
                .build()

            authResult.user?.updateProfile(profileUpdates)?.await()


            val userData = hashMapOf(
                "uid" to userId,
                "fullName" to user.fullName,
                "role" to user.role.name,
                "address" to user.address,
                "phone" to user.phone,
                "phoneAlt" to user.phoneAlt,
                "email" to user.email,
                "createdAt" to Timestamp.now(),
                "updatedAt" to Timestamp.now(),
                "password" to user.password,
                "isActive" to true,
                "emailVerified" to false
            )

            firestore.collection("users")
                .document(userId)
                .set(userData)
                .await()


            Resource.Success("User created successfully with ID: $userId")

        } catch (e: Exception) {
            try {
                auth.currentUser?.delete()?.await()
            } catch (deleteException: Exception) {

            }

            Resource.Error(e.message ?: "An unknown error occurred")
        }
    }

    suspend fun isEmailExists(email: String): Boolean {
        return try {
            val snapshot = firestore.collection("users")
                .whereEqualTo("email", email)
                .limit(1)
                .get()
                .await()
            !snapshot.isEmpty
        } catch (e: Exception) {
            false
        }
    }

}