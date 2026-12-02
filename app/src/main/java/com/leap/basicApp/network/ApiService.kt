package com.leap.basicApp.network

import com.leap.basicApp.model.response.UserApiResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("api/users")
    suspend fun getUsers(): Response<List<UserApiResponse>>
}