package com.arddz.simplef1.di

import com.arddz.simplef1.data.repository.SessionRepositoryImpl
import com.arddz.simplef1.domain.repository.SessionRepository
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
    abstract fun bindSessionRepository(
        implementation: SessionRepositoryImpl,
    ): SessionRepository
}
