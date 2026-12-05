package com.example.mycomposeapp.data.repository

import com.example.mycomposeapp.data.remote.AuthApi
import com.example.mycomposeapp.data.remote.dto.toDomain
import com.example.mycomposeapp.domain.model.User
import com.example.mycomposeapp.domain.repository.AuthRepository
import kotlin.coroutines.cancellation.CancellationException

/** Implements the domain contract using the API. Converts exceptions into Result. */
class AuthRepositoryImpl(
    private val api: AuthApi,
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<User> =
        try {
            Result.success(api.login(username, password).toDomain())
        } catch (e: CancellationException) {
            throw e // never swallow coroutine cancellation
        } catch (e: Exception) {
            Result.failure(e)
        }
}
