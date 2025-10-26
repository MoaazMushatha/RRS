package com.ref.rrs.feature.initiative.di

import android.app.Application
import com.ref.rrs.feature.initiative.data.repository.SharedPrefsRepositoryImpl
import com.ref.rrs.feature.initiative.domain.repository.SharedPrefsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SharedPrefsModule {

    @Provides
    @Singleton
    fun provideSharedPrefsRepository(app: Application): SharedPrefsRepository {
        return SharedPrefsRepositoryImpl(app)
    }
}