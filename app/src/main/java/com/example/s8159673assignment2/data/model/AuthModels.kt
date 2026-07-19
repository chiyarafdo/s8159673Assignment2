package com.example.s8159673assignment2.data.model


data class AuthRequest(
    val username: String,
    val password: String
)


data class AuthResponse(
    val keypass: String
)
