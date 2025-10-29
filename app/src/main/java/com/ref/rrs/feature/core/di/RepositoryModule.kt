package com.ref.rrs.feature.core.di

import android.app.Application
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.ref.rrs.feature.authentication.data.AuthRepository
import com.ref.rrs.feature.authentication.data.AuthRepositoryImpl
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.InitiativeRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.InitiativeRepositoryImpl
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.NotificationRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.NotificationRepositoryImpl
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.UserRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.UserRepositoryImpl
import com.ref.rrs.feature.profile.ProfileRepository
import com.ref.rrs.feature.profile.ProfileRepositoryImpl
import com.ref.rrs.feature.profile.SharedPrefsRepository
import com.ref.rrs.feature.profile.SharedPrefsRepositoryImpl
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.Provides
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideInitiativeRepository(
        firestore: FirebaseFirestore,
        auth: FirebaseAuth
    ): InitiativeRepository {
        return InitiativeRepositoryImpl(firestore, auth)
    }


    @Provides
    @Singleton
    fun provideUserRepository(firestore: FirebaseFirestore): UserRepository {
        return UserRepositoryImpl(firestore)
    }

    @Provides
    @Singleton
    fun provideNotificationRepository(firestore: FirebaseFirestore): NotificationRepository {
        return NotificationRepositoryImpl(firestore)
    }

    @Provides
    @Singleton
    fun provideProfileRepository(
        firestore: FirebaseFirestore,
        storage: FirebaseStorage,
        sharedPrefs: SharedPrefsRepository
    ): ProfileRepository {
        return ProfileRepositoryImpl(firestore, storage, sharedPrefs)
    }

    @Provides
    @Singleton
    fun provideSharedPrefsRepository(app: Application): SharedPrefsRepository {
        return SharedPrefsRepositoryImpl(app)
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        firestore: FirebaseFirestore,
        app: Application
    ): AuthRepository {
        return AuthRepositoryImpl(firestore, app)
    }
}