package com.leap.basicApp.network

import com.leap.basicApp.model.request.UserApiRequest
import com.leap.basicApp.model.response.CreateUserResponse
import com.leap.basicApp.model.response.UserApiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("api/users")
    suspend fun getUsers(): Response<List<UserApiResponse>>


    @POST("api/users")
    suspend fun createUser(@Body user: UserApiRequest): Response<CreateUserResponse>
}