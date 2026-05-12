package com.example.networklibrary.data.repositoryImpl

import com.example.networklibrary.data.dataSources.ApiCallAdapter
import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dataSources.map
import com.example.networklibrary.data.dataSources.service.AuthService
import com.example.networklibrary.data.dto.AuthRequest
import com.example.networklibrary.data.dto.AuthResponse
import com.example.networklibrary.data.dto.RegisterRequest
import com.example.networklibrary.data.dto.UserDto
import com.example.networklibrary.data.mappers.toDomain
import com.example.networklibrary.domain.entities.User
import com.example.networklibrary.domain.repository.AuthRepository
import javax.inject.Inject


// Назначение: Реализация репозитория AuthRepository для управления данными пользователей через API
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
class AuthRepositoryImpl @Inject constructor(private val api: AuthService) : AuthRepository {
    override suspend fun auth(authRequest: AuthRequest): NetworkResult<AuthResponse> {
        return ApiCallAdapter.safeApiCall { api.auth(authRequest) }
    }

    override suspend fun register(registerRequest: RegisterRequest): NetworkResult<User> {
        return ApiCallAdapter.safeApiCall { api.register(registerRequest) }.map { it.toDomain() }
    }
}