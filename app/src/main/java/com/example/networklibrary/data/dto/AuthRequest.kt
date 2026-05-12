package com.example.networklibrary.data.dto

// Назначение: dto для отправки данных на вход
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
data class AuthRequest(
    val identity: String,
    val password: String
)
