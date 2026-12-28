package com.mdsahil.vaelor.models

data class User(
    val id: String,
    val email: String,
    val passwordHash: String
)