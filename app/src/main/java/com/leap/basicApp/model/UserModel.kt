package com.leap.basicApp.model

data class UserModel(
    val id: Int,
    val name: String,
    val email: String,
    val age: Int
)


data class User(
    val id: Int,
    val name: String,
    val age: Int
)