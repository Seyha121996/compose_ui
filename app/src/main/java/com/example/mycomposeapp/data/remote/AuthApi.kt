package com.example.mycomposeapp.data.remote

import com.example.mycomposeapp.data.remote.dto.LoginResponseDto

/** Remote data source. Later this becomes a Retrofit or Ktor interface. */
interface AuthApi {
    suspend fun login(username: String, password: String): LoginResponseDto
}
