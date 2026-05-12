package com.example.networklibrary.data.repositoryImpl

import com.example.networklibrary.data.dataSources.ApiCallAdapter
import com.example.networklibrary.data.dataSources.NetworkResult
import com.example.networklibrary.data.dataSources.service.FilesService
import com.example.networklibrary.domain.repository.FilesRepository
import okhttp3.ResponseBody
import javax.inject.Inject

// Назначение: Реализация репозитория FilesRepository для управления данными пользователей через API
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
class FilesRepositoryImpl @Inject constructor (private val api: FilesService): FilesRepository {
    override suspend fun getPhoto(id: String, fileName: String): NetworkResult<ResponseBody> {
        return ApiCallAdapter.safeApiCall { api.getPhoto(id,fileName) }
    }
}