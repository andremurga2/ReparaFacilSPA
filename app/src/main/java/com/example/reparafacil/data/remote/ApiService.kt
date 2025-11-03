package com.example.reparafacil.data.remote

import retrofit2.Response
import retrofit2.http.*

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val token: String, val user: UserDto)
data class UserDto(val id: String, val name: String, val email: String, val avatarUrl: String?)
data class ReparacionDto(
    val id: Long?,
    val cliente: String,
    val descripcion: String,
    val fecha: String,
    val estado: String
)

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("auth/me")
    suspend fun me(): Response<UserDto>

    @GET("reparaciones")
    suspend fun listReparaciones(): Response<List<ReparacionDto>>

    @POST("reparaciones")
    suspend fun createReparacion(@Body r: ReparacionDto): Response<ReparacionDto>
}
