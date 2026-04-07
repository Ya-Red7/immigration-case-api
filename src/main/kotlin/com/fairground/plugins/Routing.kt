package com.fairground.plugins
import com.fairground.models.*
import com.fairground.service.PriorityService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.lang.Exception

fun Application.configureRouting(){
    val service = PriorityService()

    routing {
        post("api/v1/calculate-filing"){
            println("Received request")
            try {
                val request = call.receive<FillingRequest>()
                println("Raw Body: ${request}")
                if (request.priority_date.isEmpty() || request.country_of_origin.isEmpty() || request.visa_category.isEmpty()){
                    call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid input or Date format"))
                    return@post
                }

                val response = service.calculate(request)
                call.respond(response)
            } catch (e: Exception){
                println("Error: ${e.toString()}")
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to (e.message ?: "Invalid input or Date format")))
            }
        }
    }
}