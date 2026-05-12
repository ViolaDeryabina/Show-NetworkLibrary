package com.example.networklibrary.data.dataSources.service

import com.example.networklibrary.data.dto.UpdateProfileRequest
import com.example.networklibrary.data.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.Path

// Назначение: Описание API-интерфейса через retrofit
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
interface UserService {
    @GET("collections/users/records/{id}")
    suspend fun getProfile(@Header("Authorization")token: String, @Path("id")id: String): UserDto

    @PATCH("collections/users/records/{id}")
    suspend fun updateProfile(@Header("Authorization")token: String, @Body updateProfileRequest: UpdateProfileRequest, @Path("id")id: String): UserDto
}