package com.mdsahil.vaelor.routes

import at.favre.lib.crypto.bcrypt.BCrypt
import io.ktor.server.response.respond
import com.mdsahil.vaelor.models.AuthResponse
import com.mdsahil.vaelor.models.LoginRequest
import com.mdsahil.vaelor.models.RegisterRequest
import com.mdsahil.vaelor.repository.UserRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.routing.Route
import io.ktor.server.routing.post

fun Route.authRoutes(userRepository: UserRepository){
    post("/register") {
        val request = call.receive<RegisterRequest>()

        if (request.name.isBlank() || request.email.isBlank() || request.password.length < 6 ){
            call.respond(
                HttpStatusCode.BadRequest,
                AuthResponse(message = "Please provide a name, valid email, and password (6+ chars).")
            )
            return@post
        }
        val passwordHash = BCrypt.withDefaults()
            .hashToString(12,request.password.toCharArray())

        if (userRepository.findByEmail(request.email) != null) {
            call.respond(
                HttpStatusCode.Conflict,
                AuthResponse(
                    message = "An account with this email already exists",
                    email = request.email
                )
            )
            return@post
        }

        val user = userRepository.createUser(
            email = request.email,
            passwordHash = passwordHash
        )


        call.respond(
            HttpStatusCode.Created,
            AuthResponse(
                message = "User registered successfully",
                email = request.email
            )
        )


        post("/login") {
            val request = call.receive<LoginRequest>()

            if (request.email.isBlank() || request.password.isBlank()){
                call.respond(
                    HttpStatusCode.BadRequest,
                    AuthResponse("Email and password are required.")
                )
                return@post
            }

            val normalizedEmail = request.email.trim().lowercase()
            val user = userRepository.findByEmail(normalizedEmail)
            val isPasswordValid = user != null && BCrypt.verifyer()
                .verify(request.password.toCharArray(), user.passwordHash)
                .verified

            if (!isPasswordValid){
                call.respond(
                    HttpStatusCode.Unauthorized,
                    AuthResponse("Invalid email or password.")
                )
                return@post
            }

            call.respond(
                HttpStatusCode.OK,
                AuthResponse(
                    "Login successful",
                    email = user!!.email
                )
            )
        }
    }
}