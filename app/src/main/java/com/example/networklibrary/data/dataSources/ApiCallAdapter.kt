package com.example.networklibrary.data.dataSources

import com.example.networklibrary.common.logDebug
import com.example.networklibrary.common.logError
import com.example.networklibrary.data.dto.ApiError
import com.google.gson.Gson
import retrofit2.HttpException
import java.io.IOException

// Назначение: Адаптер для безопастного взаимодействия с API
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
object ApiCallAdapter {
    suspend fun <T> safeApiCall(call: suspend () -> T): NetworkResult<T> {
        return try {
            logDebug("ApiCallAdapter", "Обработка ответа", "Success")
            NetworkResult.Success(call())
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.toString()
            val errorMessage = try {
                val error = Gson().fromJson(errorBody, ApiError::class.java)
                error.message
            } catch (_: Exception) {
                e.message
            }
            logError("ApiCallAdapter", "Обработка ответа", "${e.code()}, $errorMessage")
            NetworkResult.Error(e.code(), errorMessage)
        }catch (e: IOException) {
            logError("ApiCallAdapter", "Обработка ответа", "$e.message")
            NetworkResult.Exception(e.message)
        }
        catch (e: Throwable) {
            logError("ApiCallAdapter", "Обработка ответа", "$e.message")
            NetworkResult.Exception(e.message)
        }
    }
}