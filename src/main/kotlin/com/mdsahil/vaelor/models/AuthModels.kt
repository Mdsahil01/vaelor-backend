package com.mdsahil.vaelor.models

import kotlinx.serialization.Serializable


    @Serializable
    data class RegisterRequest(
        val name: String,
        val email: String,
        val password: String
    )


@Serializable
   data class LoginRequest(
    val email: String,
    val password: String
)



    @Serializable
    data class AuthResponse(
        val message: String,
        val email: String? = null
    )

