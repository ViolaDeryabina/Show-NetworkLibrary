package com.example.networklibrary.data.repositoryImpl

import com.example.networklibrary.data.dataSources.ApiCallAdapter
import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dataSources.map
import com.example.networklibrary.data.dataSources.service.UserService
import com.example.networklibrary.data.dto.UpdateProfileRequest
import com.example.networklibrary.data.dto.UserDto
import com.example.networklibrary.data.mappers.toDomain
import com.example.networklibrary.domain.entities.User
import com.example.networklibrary.domain.repository.UserRepository
import javax.inject.Inject

// Назначение: Реализация репозитория UserRepository для управления данными пользователей через API
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
class UserRepositoryImpl @Inject constructor(private val api: UserService) : UserRepository {
    override suspend fun getProfile(
        token: String,
        id: String
    ): NetworkResult<User> {
        return ApiCallAdapter.safeApiCall { api.getProfile("Bearer $token", id) }
            .map { it.toDomain() }
    }

    override suspend fun updateProfile(
        token: String,
        updateProfileRequest: UpdateProfileRequest,
        id: String
    ): NetworkResult<User> {
        return ApiCallAdapter.safeApiCall {
            api.updateProfile(
                "Bearer $token",
                updateProfileRequest,
                id
            )
        }.map { it.toDomain() }
    }

}