package com.spirovski.kentapp.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val email: String,
    val password: String,
    @SerialName("first_name") val firstName: String,
    @SerialName("last_name") val lastName: String,
    val phone: String

)

@Serializable
data class LoginRequest(
    val email: String, val password: String

)

@Serializable
data class UserDto(
    val id: Int,
    val email: String,
    @SerialName("first_name") val firstName: String,
    @SerialName("last_name") val lastName: String,
    val phone: String,
    val role: String

)

@Serializable
data class AuthResponse(val access: String, val refresh: String, val user: UserDto)