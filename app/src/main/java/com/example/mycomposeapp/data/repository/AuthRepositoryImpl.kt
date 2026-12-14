package com.example.mycomposeapp.data.repository

import com.example.mycomposeapp.data.local.UserPreferences
import com.example.mycomposeapp.data.remote.AuthApi
import com.example.mycomposeapp.data.remote.dto.toDomain
import com.example.mycomposeapp.domain.model.User
import com.example.mycomposeapp.domain.repository.AuthRepository
import kotlin.coroutines.cancellation.CancellationException

/** Implements the domain contract using the API and local UserPreferences. */
class AuthRepositoryImpl(
    private val api: AuthApi,
    private val userPreferences: UserPreferences,
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<User> =
        try {
            val user = api.login(username, password).toDomain()
            userPreferences.saveUser(user)
            Result.success(user)
        } catch (e: CancellationException) {
            throw e // never swallow coroutine cancellation
        } catch (e: Exception) {
            Result.failure(e)
        }

    override fun getSavedUser(): User? = userPreferences.getUser()

    override fun logout() {
        userPreferences.clearUser()
    }
}
