package com.ref.rrs.feature.core.di

<<<<<<< HEAD
import android.content.Context
import android.content.SharedPreferences
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
=======
import com.google.firebase.Firebase
>>>>>>> feature/dashboard
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.google.firebase.messaging.messaging
import com.google.firebase.storage.storage
<<<<<<< HEAD
import com.ref.rrs.feature.authentication.data.AuthRepository
import com.ref.rrs.feature.authentication.data.AuthRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
=======
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
>>>>>>> feature/dashboard
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CoreModule {

<<<<<<< HEAD

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return Firebase.auth
    }


=======
>>>>>>> feature/dashboard
    @Provides
    @Singleton
    fun provideFirebaseFirestore() = Firebase.firestore

<<<<<<< HEAD
=======
    @Provides
    @Singleton
    fun provideFirebaseAuth() = Firebase.auth
>>>>>>> feature/dashboard

    @Provides
    @Singleton
    fun provideFirebaseStorage() = Firebase.storage

    @Provides
    @Singleton
    fun provideFirebaseFCM() = Firebase.messaging
<<<<<<< HEAD



    @Provides
    @Singleton
    fun provideSharedPreferences(@ApplicationContext context: Context): SharedPreferences {
        return context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    }


    @Provides
    @Singleton
    fun provideAuthRepository(
        firebaseAuth: FirebaseAuth,
        prefs: SharedPreferences
    ): AuthRepository {
        return AuthRepositoryImpl(firebaseAuth, prefs)
    }

=======
>>>>>>> feature/dashboard
}