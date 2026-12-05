package com.example.mycomposeapp.presentation.profile

import androidx.compose.runtime.Immutable

/** UI state for the Profile & Settings screen. */
@Immutable
data class ProfileUiState(
    val username: String = "Tha Seyha",
    val email: String = "seyha@example.com",
    val isDarkMode: Boolean = false,
    val notificationsEnabled: Boolean = true,
    val isLoading: Boolean = false,
    val isLoggedOut: Boolean = false,
)
