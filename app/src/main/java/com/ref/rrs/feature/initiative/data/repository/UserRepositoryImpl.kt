package com.ref.rrs.feature.initiative.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.ref.rrs.feature.initiative.domain.model.Role
import com.ref.rrs.feature.initiative.domain.model.User
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import kotlinx.coroutines.tasks.await

class UserRepositoryImpl(
    private val firestore: FirebaseFirestore
) : UserRepository {

    @Throws(IllegalArgumentException::class)
    override suspend fun getUser(id: String): User {
        val document = firestore.collection("users")
            .document(id)
            .get()
            .await()

        if (!document.exists())
            throw IllegalArgumentException("User of {$id} not found")

        return User(
            id = document.id,
            fullName = document.getString("fullName")!!,
            email = document.getString("email")!!,
            phone = document.getString("phone")!!,
            phoneAlt = document.getString("phoneAlt")!!,
            role = when (document.getString("role")!![0]) {
                'A' -> Role.Admin
                'C' -> Role.Coordinator
                else -> Role.Executor
            },
            address = document.getString("address")!!,
            imageUrl = document.getString("imageUrl") ?: ""
        )
    }
}