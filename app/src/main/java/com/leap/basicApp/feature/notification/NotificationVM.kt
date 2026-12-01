package com.leap.basicApp.feature.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leap.basicApp.network.ApiService
import com.leap.basicApp.network.RetrofitClient
import kotlinx.coroutines.launch

class NotificationVM (
    private val apiService: ApiService
): ViewModel(){
//    private val retrofitClient = RetrofitClient.instance
    fun getUserList(){
        viewModelScope.launch {
            val response = apiService.getUsers()
            println("====> NotificationVM getUserList $response")
        }
    }
    init {

        getUserList()
    }
}