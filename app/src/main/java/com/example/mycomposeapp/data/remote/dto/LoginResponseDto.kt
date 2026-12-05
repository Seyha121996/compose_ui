package com.example.mycomposeapp.data.remote.dto

import com.example.mycomposeapp.domain.model.User

/** Shape of the JSON the server returns. Field names follow the API, not the app. */
data class LoginResponseDto(
    val userId: Int,
    val userName: String,
    val accessToken: String,
)

/** Mapper: API model -> domain model (Dart: an extension method or fromDto). */
fun LoginResponseDto.toDomain(): User = User(
    id = userId.toString(),
    username = userName,
    token = accessToken,
)
