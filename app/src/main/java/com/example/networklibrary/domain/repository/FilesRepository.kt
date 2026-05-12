package com.example.networklibrary.domain.repository

import com.example.networklibrary.data.dataSources.NetworkResult
import okhttp3.ResponseBody

// Назначение: Описание методов для работы с данными
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
interface FilesRepository {
    suspend fun getPhoto(id: String,fileName: String): NetworkResult<ResponseBody>
}