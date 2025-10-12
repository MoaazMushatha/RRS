package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.ref.rrs.feature.dashboard.domain.model.User
import com.ref.rrs.feature.dashboard.domain.model.UserRole
import com.ref.rrs.feature.utils.Resource
import kotlinx.coroutines.tasks.await
import javax.inject.Inject




class UserRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
) : UserRepository {

    override suspend fun getUsersByRole(role: UserRole): Resource<List<User>> {
        return try {
            val snapshot = firestore.collection("users")
                .whereEqualTo("role", role.name)
                .whereEqualTo("isActive", true)
                .get()
                .await()

            val users = snapshot.documents.map { it.toUser() }

            Resource.Success(users)
        } catch (e: Exception) {
            Log.e("UserRepository", "Error fetching users by role: ${role.name}", e)
            Resource.Error(e.message ?: "فشل في جلب المستخدمين")
        }
    }

    private fun DocumentSnapshot.toUser(): User {
        return User(
            fullName = getString("fullName") ?: "",
            role = UserRole.valueOf(getString("role") ?: "EXECUTER"),
            address = getString("address") ?: "",
            phone = getString("phone") ?: "",
            phoneAlt = getString("phoneAlt") ?: "",
            email = getString("email") ?: "",
            isActive = getBoolean("isActive") ?: true,
            uid = id
        )
    }
}

