package com.mdsahil.vaelor.routes

import io.ktor.server.response.respond
import com.mdsahil.vaelor.models.AuthResponse
import com.mdsahil.vaelor.models.RegisterRequest
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.routing.Route
import io.ktor.server.routing.post

fun Route.authRoutes(){
    post("/register") {
        val request = call.receive<RegisterRequest>()

        if (request.name.isBlank() || request.email.isBlank() || request.password.length < 6 ){
            call.respond(
                HttpStatusCode.BadRequest,
                AuthResponse(message = "Please provide a name, valid email, and password (6+ chars).")
            )
            return@post
        }
        call.respond(
            HttpStatusCode.Created,
            AuthResponse(
                message = "User registered successfully",
                email = request.email
            )
        )
    }
}