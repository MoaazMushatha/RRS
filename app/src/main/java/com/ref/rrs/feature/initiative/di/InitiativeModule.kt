package com.ref.rrs.feature.initiative.di

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.ref.rrs.feature.initiative.data.repository.InitiativeRepositoryImpl
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object InitiativeModule {

    @Provides
    @Singleton
    fun provideInitiativeRepository(
        firestore: FirebaseFirestore,
        storage: FirebaseStorage
    ): InitiativeRepository {
        return InitiativeRepositoryImpl(firestore, storage)
    }
}