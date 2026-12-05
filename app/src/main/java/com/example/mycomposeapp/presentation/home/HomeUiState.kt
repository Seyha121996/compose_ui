package com.example.mycomposeapp.presentation.home

import androidx.compose.runtime.Immutable

@Immutable
data class HomeUiState(
    val sessionSeconds: Long = 0,
    val quote: String = "",
) {
    /** 75 -> "01:15" */
    val sessionTimeText: String
        get() = "%02d:%02d".format(sessionSeconds / 60, sessionSeconds % 60)
}
