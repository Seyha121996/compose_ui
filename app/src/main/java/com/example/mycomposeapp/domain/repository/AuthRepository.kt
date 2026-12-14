package com.example.mycomposeapp.domain.repository

import com.example.mycomposeapp.domain.model.User

/**
 * Contract only (Dart: abstract class).
 * The domain layer says WHAT it needs; the data layer decides HOW.
 */
interface AuthRepository {
    suspend fun login(username: String, password: String): Result<User>
    fun getSavedUser(): User?
    fun logout()
}
