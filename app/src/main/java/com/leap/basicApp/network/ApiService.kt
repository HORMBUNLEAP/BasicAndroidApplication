package com.leap.basicApp.network

import com.leap.basicApp.model.User
import retrofit2.http.GET

interface ApiService {

    @GET("/users")
    suspend fun getUsers(): List<User>
}