package com.example.networklibrary.domain.repository

import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dto.UpdateProfileRequest
import com.example.networklibrary.data.dto.UserDto
import com.example.networklibrary.domain.entities.User

// Назначение: Описание методов для работы с данными
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
interface UserRepository {
    suspend fun getProfile(token: String, id: String): NetworkResult<User>
    suspend fun updateProfile(token: String, updateProfileRequest: UpdateProfileRequest, id: String): NetworkResult<User>

}
