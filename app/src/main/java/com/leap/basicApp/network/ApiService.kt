package com.leap.basicApp.network

import com.leap.basicApp.model.request.UserApiRequest
import com.leap.basicApp.model.response.CreateUserResponse
import com.leap.basicApp.model.response.UserApiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("api/users")
    suspend fun getUsers(): Response<List<UserApiResponse>>

    @POST("api/users")
    suspend fun createUser(@Body user: UserApiRequest): Response<CreateUserResponse>

    @PUT("api/users/{id}")
    suspend fun updateUser(
        @Path("id") id: Int,
        @Body user: UserApiRequest
    ): Response<UserApiResponse>

    @DELETE("api/users/{id}")
    suspend fun deleteUser(
        @Path("id") id: Int
    ): Response<Unit>
}
