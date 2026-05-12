package com.example.networklibrary.domain.entities

data class User(
    val id: String,
    val email: String?,
    val emailVisibility: Boolean,
    val verified: Boolean,
    val photo: String,
    val firstName: String,
    val lastName: String,
    val address: String,
    val phone: String
)
