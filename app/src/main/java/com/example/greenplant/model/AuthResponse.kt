package com.example.greenplant.model

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val data: AuthData?
)

data class AuthData(
    val message: String?,
    val userId: Int?,
    val name: String?,
    val email: String?
)