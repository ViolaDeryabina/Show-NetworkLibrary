package com.example.networklibrary.data.mappers

import com.example.networklibrary.data.dto.UserDto
import com.example.networklibrary.domain.entities.User

fun UserDto.toDomain(): User {
    return User(
        id = this.id,
        email = this.email,
        emailVisibility = this.emailVisibility,
        verified = this.verified,
        photo = this.photo,
        firstName = this.firstName,
        lastName = this.lastName,
        address = this.address,
        phone = this.phone
    )
}