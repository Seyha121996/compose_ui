package com.example.mycomposeapp.presentation.login

import androidx.compose.runtime.Immutable
import com.example.mycomposeapp.domain.model.User
import com.example.mycomposeapp.domain.usecase.LoginUseCase

/** Everything the login screen needs to draw itself. */
@Immutable
data class LoginUiState(
    val username: String = "sam",
    val password: String = "123456",
    val showPassword: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val loggedInUser: User? = null,
) {
    val isPasswordTooShort: Boolean
        get() = password.isNotEmpty() && password.length < LoginUseCase.MIN_PASSWORD_LENGTH

    val canSubmit: Boolean
        get() = username.isNotBlank() &&
            password.length >= LoginUseCase.MIN_PASSWORD_LENGTH &&
            !isLoading
}
