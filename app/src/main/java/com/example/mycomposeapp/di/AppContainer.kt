package com.example.mycomposeapp.di

import android.content.Context
import com.example.mycomposeapp.data.local.UserPreferences
import com.example.mycomposeapp.data.remote.AuthApi
import com.example.mycomposeapp.data.remote.FakeAuthApi
import com.example.mycomposeapp.data.repository.AuthRepositoryImpl
import com.example.mycomposeapp.domain.repository.AuthRepository
import com.example.mycomposeapp.data.repository.QuoteRepositoryImpl
import com.example.mycomposeapp.domain.repository.QuoteRepository
import com.example.mycomposeapp.domain.usecase.LoginUseCase
import com.example.mycomposeapp.domain.usecase.ObserveQuotesUseCase

/**
 * Manual dependency injection (Dart: get_it).
 * The only place that knows which implementation is used.
 */
object AppContainer {
    private lateinit var userPreferences: UserPreferences

    private val authApi: AuthApi by lazy { FakeAuthApi() }
    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(authApi, userPreferences)
    }

    val loginUseCase: LoginUseCase by lazy { LoginUseCase(authRepository) }

    private val quoteRepository: QuoteRepository by lazy { QuoteRepositoryImpl() }
    val observeQuotesUseCase: ObserveQuotesUseCase by lazy { ObserveQuotesUseCase(quoteRepository) }

    fun init(context: Context) {
        if (!::userPreferences.isInitialized) {
            userPreferences = UserPreferences(context.applicationContext)
        }
    }
}
