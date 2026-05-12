package com.example.networklibrary.common

import android.util.Log

// Назначение: Вспомогательные функции для вывода логов
// Автор: Дерябина В.Н.
// Дата создания 12.05.2026
fun logDebug(tag: String, title: String,description: String){
    Log.d("[$tag]","$title - $description")
}

fun logInfo(tag: String, title: String,description: String){
    Log.i("[$tag]","$title - $description")
}

fun logError(tag: String, title: String,description: String){
    Log.e("[$tag]","$title - $description")
}
