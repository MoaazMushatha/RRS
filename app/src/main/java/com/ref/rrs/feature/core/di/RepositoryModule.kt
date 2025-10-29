package com.ref.rrs.feature.core.di

import com.ref.rrs.feature.notifications.data.repository.NotificationRepository
import com.ref.rrs.feature.notifications.data.repository.NotificationRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindNotificationRepository(
        repositoryImpl: NotificationRepositoryImpl
    ): NotificationRepository
}