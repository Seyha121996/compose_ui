package com.example.mycomposeapp.domain.usecase

import com.example.mycomposeapp.domain.model.User
import com.example.mycomposeapp.domain.repository.AuthRepository

/** One business action = one use case. Business rules live here, not in the UI. */
class LoginUseCase(
    private val authRepository: AuthRepository,
) {
    // `operator fun invoke` lets you call it like a function: loginUseCase(u, p)
    suspend operator fun invoke(username: String, password: String): Result<User> {
        if (username.isBlank()) {
            return Result.failure(IllegalArgumentException("Username is required"))
        }
        if (password.length < MIN_PASSWORD_LENGTH) {
            return Result.failure(
                IllegalArgumentException("Password must be at least $MIN_PASSWORD_LENGTH characters"),
            )
        }
        return authRepository.login(username.trim(), password)
    }

    companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }
}
