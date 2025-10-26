package com.ref.rrs.feature.core.di

<<<<<<< HEAD



import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.InitiativeRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.InitiativeRepositoryImpl
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.NotificationRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.NotificationRepositoryImpl
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.UserRepository
import com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.data.repository.UserRepositoryImpl
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.Binds
import javax.inject.Singleton



@Module
@InstallIn(SingletonComponent::class)
abstract class  RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindInitiativeRepository(
        impl: InitiativeRepositoryImpl
    ): InitiativeRepository


    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository

    @Binds
    @Singleton
    abstract fun bindNotificationRepository(
        impl: NotificationRepositoryImpl
    ): NotificationRepository
}
=======
import com.ref.rrs.feature.profile.ProfileRepository
import com.ref.rrs.feature.profile.ProfileRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindProfileRepository(
        impl: ProfileRepositoryImpl
    ): ProfileRepository
}
>>>>>>> feature/profile
