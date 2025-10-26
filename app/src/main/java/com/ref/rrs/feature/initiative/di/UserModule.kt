package com.ref.rrs.feature.initiative.di

import com.google.firebase.firestore.FirebaseFirestore
import com.ref.rrs.feature.initiative.data.repository.UserRepositoryImpl
import com.ref.rrs.feature.initiative.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserModule {

    @Provides
    @Singleton
    fun provideUserRepository(firestore: FirebaseFirestore): UserRepository {
        return UserRepositoryImpl(firestore = firestore)
    }
}