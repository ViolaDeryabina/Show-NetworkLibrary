package com.example.networklibrary.data.dto

import com.google.gson.annotations.SerializedName

// Назначение: dto для отправки данных на регистрацию
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
data class RegisterRequest(
    val email: String,
    val password: String,
    val passwordConfirm: String,
    @SerializedName("firstname")
    val firstName: String
)
