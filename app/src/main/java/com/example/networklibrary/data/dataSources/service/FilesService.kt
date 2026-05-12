package com.example.networklibrary.data.dataSources.service

import okhttp3.ResponseBody
import retrofit2.http.GET
import retrofit2.http.Path

// Назначение: Описание API-интерфейса через retrofit
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
interface FilesService {
    @GET("files/users/{id}/{filename}")
    suspend fun getPhoto(@Path("id") id: String, @Path("filename") fileName: String): ResponseBody
}