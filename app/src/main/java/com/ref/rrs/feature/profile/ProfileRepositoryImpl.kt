package com.ref.rrs.feature.profile

import android.net.Uri
import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.ref.rrs.feature.utils.Resource
import com.ref.rrs.feature.profile.data.User
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.tasks.await



@Singleton
class ProfileRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage,
    private val auth: FirebaseAuth
) : ProfileRepository {

    private val usersCollection = firestore.collection("users")
    private val storageRef = storage.reference.child("profile_pictures")

    override suspend fun getUserProfile(userId: String): Resource<User> {
        return try {
            val document = usersCollection.document(userId).get().await()
            val user = document.toObject(User::class.java)
            if (user != null) {
                Log.d("ProfileRepo", "User fetched: ${user.fullName}, ${user.email}")
                Resource.Success(user)
            }
            else Resource.Error("User data not found.")
        } catch (e: Exception) {
            Log.e("ProfileRepo", "Error: ${e.message}")
            Resource.Error(e.localizedMessage ?: "Failed to fetch user profile.")
        }
    }


    override suspend fun updateUserProfile(user: User): Resource<Unit> {
        val userId = auth.currentUser?.uid ?: return Resource.Error("User not logged in.")
        return try {
            val updates = mapOf(
                "fullName" to user.fullName,
                "email" to user.email,
                "phone" to user.phone,
                "phoneAlt" to user.phoneAlt,
                "address" to user.address,
                "profileImageUrl" to user.profileImageUrl,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            usersCollection.document(userId).update(updates).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Failed to update user profile.")
        }
    }

    override suspend fun uploadProfilePicture(uri: Uri, userId: String): Resource<String> {
        return try {
            val imageRef = storageRef.child("$userId.jpg")
            imageRef.putFile(uri).await()
            val downloadUrl = imageRef.downloadUrl.await().toString()
            Resource.Success(downloadUrl)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Failed to upload profile picture.")
        }
    }

    override fun logout() {
        auth.signOut()
    }
}
