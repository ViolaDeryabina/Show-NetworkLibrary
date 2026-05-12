package com.example.networklibrary.data.dataSources.module

import com.example.networklibrary.data.repositoryImpl.AuthRepositoryImpl
import com.example.networklibrary.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// Назначение: абстрактный класс для создания связи между интерфейсом и его реализацией
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {

    @Binds
    @Singleton
    abstract fun bindsAuthModule(authRepositoryImpl: AuthRepositoryImpl): AuthRepository
}