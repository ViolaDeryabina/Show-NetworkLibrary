package com.example.networklibrary.data.dto

import com.google.gson.annotations.SerializedName

data class UpdateProfileRequest(
    @SerializedName("firstname")
    val firstName: String,
    @SerializedName("lastname")
    val lastName: String,
    val address: String,
    val photo: String?
)
