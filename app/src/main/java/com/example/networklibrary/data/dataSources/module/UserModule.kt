package com.example.networklibrary.data.dataSources.module

import com.example.networklibrary.data.repositoryImpl.UserRepositoryImpl
import com.example.networklibrary.domain.repository.UserRepository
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
abstract class UserModule {
    @Binds
    @Singleton
    abstract fun bindsUserService(userRepositoryImpl: UserRepositoryImpl): UserRepository
}