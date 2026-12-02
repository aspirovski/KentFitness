package com.spirovski.kentapp.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.isSuccess
import kotlin.coroutines.cancellation.CancellationException

class AuthRepository(private val client: HttpClient, private val tokens: TokenStorage) {

    val isLoggedIn: Boolean get() = tokens.isLoggedIn

    suspend fun login(email: String, password: String): Result<UserDto> =
        authCall("auth/login/", LoginRequest(email.trim(), password))

    suspend fun register(request: RegisterRequest): Result<UserDto> =
        authCall("auth/register/", request)

    private suspend inline fun <reified T> authCall(path: String, body: T): Result<UserDto> {

        return try {
            val response = client.post(path) { setBody(body) }

            if (response.status.isSuccess()) {
                val auth = response.body<AuthResponse>()
                tokens.save(auth)
                Result.success(auth.user)

            }else {
                Result.failure(ApiException(response.errorMessage()))
            }

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(ApiException("Couldn't connect to the server: ${e.message}"))
        }

    }

}