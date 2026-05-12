package com.example.networklibrary.data.dataSources.service

import com.example.networklibrary.data.dto.AuthRequest
import com.example.networklibrary.data.dto.AuthResponse
import com.example.networklibrary.data.dto.RegisterRequest
import com.example.networklibrary.data.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.POST

// Назначение: Описание API-интерфейса через retrofit
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
interface AuthService {
    @POST("collections/users/auth-with-password")
    suspend fun auth(@Body authRequest: AuthRequest): AuthResponse

    @POST("collections/users/records")
    suspend fun register(@Body registerRequest: RegisterRequest): UserDto
}