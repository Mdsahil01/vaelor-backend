package com.mdsahil.vaelor.plugins

import com.mdsahil.vaelor.repository.UserRepository
import com.mdsahil.vaelor.routes.authRoutes
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.resources.get

fun Application.configureRouting() {
    val  userRepository = UserRepository()
    routing {
        authRoutes(userRepository)
    }
}