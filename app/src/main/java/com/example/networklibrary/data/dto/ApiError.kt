package com.example.networklibrary.data.dto

import android.os.Message


// Назначение: dto для обработк ошибок от сервера
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
data class ApiError(
    val status: Int,
    val message: String?
)
