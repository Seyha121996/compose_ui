package com.example.mycomposeapp.domain.model

/** Business model used by the whole app. Knows nothing about APIs or UI. */
data class User(
    val id: String,
    val username: String,
    val token: String,
)
