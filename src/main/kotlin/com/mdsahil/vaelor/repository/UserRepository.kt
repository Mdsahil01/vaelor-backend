package com.mdsahil.vaelor.repository

import com.mdsahil.vaelor.models.User
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class UserRepository {
    private val userByEmail = ConcurrentHashMap<String, User>()

    fun findByEmail(email: String): User?{
        return userByEmail[email.lowercase()]
    }
    fun createUser(email: String,passwordHash: String): User{
        val normalizedEmail  = email.lowercase()
        val user = User(
            id = UUID.randomUUID().toString(),
            email = normalizedEmail,
            passwordHash = passwordHash
        )
        userByEmail[normalizedEmail]  = user
        return user

    }
}