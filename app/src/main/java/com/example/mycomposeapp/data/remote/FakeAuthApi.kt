package com.example.mycomposeapp.data.remote

import com.example.mycomposeapp.data.remote.dto.LoginResponseDto
import kotlinx.coroutines.delay

/**
 * Pretend server so you can practise without a backend.
 * Correct password: 123456
 */
class FakeAuthApi : AuthApi {
    override suspend fun login(username: String, password: String): LoginResponseDto {
        delay(1_000) // simulate network
        if (password != "123456") {
            throw IllegalStateException("Wrong username or password")
        }
        return LoginResponseDto(
            userId = 1,
            userName = username,
            accessToken = "fake-token-123",
        )
    }
}
