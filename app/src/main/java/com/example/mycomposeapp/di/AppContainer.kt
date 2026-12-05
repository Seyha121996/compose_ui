package com.example.mycomposeapp.di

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
 * The only place that knows which implementation is used:
 * swap FakeAuthApi for a real API here. Later you can replace this with Hilt.
 */
object AppContainer {
    private val authApi: AuthApi by lazy { FakeAuthApi() }
    private val authRepository: AuthRepository by lazy { AuthRepositoryImpl(authApi) }

    val loginUseCase: LoginUseCase by lazy { LoginUseCase(authRepository) }

    private val quoteRepository: QuoteRepository by lazy { QuoteRepositoryImpl() }
    val observeQuotesUseCase: ObserveQuotesUseCase by lazy { ObserveQuotesUseCase(quoteRepository) }
}
