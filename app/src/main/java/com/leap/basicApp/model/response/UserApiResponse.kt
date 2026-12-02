package com.leap.basicApp.model.response

import com.google.gson.annotations.SerializedName

data class UserApiResponse (
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("age")
    val age: Int
)