package com.example.networklibrary.data.dto

import com.google.gson.annotations.SerializedName

data class UserDto(
    val collectionId: Boolean,
    val collectionName: String,
    val id: String,
    val email: String?,
    val emailVisibility: Boolean,
    val verified: Boolean,
    val photo: String,
    @SerializedName("firstname")
    val firstName: String,
    @SerializedName("lastname")
    val lastName: String,
    val address: String,
    val phone: String,
    val created: String,
    val updated: String
)
