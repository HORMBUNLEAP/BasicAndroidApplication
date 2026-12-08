package com.leap.basicApp.model.request

import com.google.gson.annotations.SerializedName

data class UserApiRequest(
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("name")
    val name: String,
    @SerializedName("age")
    val age: Int
)
