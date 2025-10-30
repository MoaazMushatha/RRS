package com.ref.rrs.feature.notifications.di

import android.app.Application
import com.google.firebase.firestore.FirebaseFirestore
import com.ref.rrs.feature.notifications.data.repository.NotificationRepository
import com.ref.rrs.feature.notifications.data.repository.NotificationRepositoryImpl
import com.ref.rrs.feature.notifications.data.repository.SharedPrefsRepository
import com.ref.rrs.feature.notifications.data.repository.SharedPrefsRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NotificationsModule {

    @Provides
    @Singleton
    fun provideSharedPrefsRepository(app: Application): SharedPrefsRepository {
        return SharedPrefsRepositoryImpl(app)
    }

    @Provides
    @Singleton
    fun provideNotificationRepository(firestore: FirebaseFirestore): NotificationRepository {
        return NotificationRepositoryImpl(firestore)
    }
}