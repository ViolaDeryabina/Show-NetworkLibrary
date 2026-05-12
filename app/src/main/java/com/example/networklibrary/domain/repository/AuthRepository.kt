package com.example.networklibrary.domain.repository

import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dto.AuthRequest
import com.example.networklibrary.data.dto.AuthResponse
import com.example.networklibrary.data.dto.RegisterRequest
import com.example.networklibrary.data.dto.UserDto
import com.example.networklibrary.domain.entities.User

// Назначение: Описание методов для работы с данными
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
interface AuthRepository {
    suspend fun auth(authRequest: AuthRequest): NetworkResult<AuthResponse>
    suspend fun register(registerRequest: RegisterRequest): NetworkResult<User>
}