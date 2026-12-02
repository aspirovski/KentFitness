package com.spirovski.kentapp.data

import com.spirovski.kentapp.apiBaseUrl
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive


fun createHttpClient(): HttpClient = HttpClient {

    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }

    install(HttpTimeout){
        requestTimeoutMillis = 15_000
    }

    defaultRequest {
        url(apiBaseUrl)
        contentType(ContentType.Application.Json)
    }

}

class ApiException(message: String) : Exception(message)

    suspend fun HttpResponse.errorMessage(): String {

        val fallback = "Something went wrong (${status.value})"

        return try {

            val json = Json.parseToJsonElement(bodyAsText()).jsonObject  //takes django json and parse into kotlin json and make as object

            json["detail"]?.jsonPrimitive?.contentOrNull // check if field detail exist;
                ?: json.entries.firstOrNull()?.let { (field, value) ->
                    val message = (value as? JsonArray)?.firstOrNull()?.jsonPrimitive?.contentOrNull
                        ?: value.toString()
                    val label = field.replace('_', ' ').replaceFirstChar { it.uppercase() }
                    "$label: $message"
                }
                ?: fallback

        } catch (e: Exception) {
            fallback
        }
    }



