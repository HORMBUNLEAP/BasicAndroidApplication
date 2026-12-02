package com.leap.basicApp.feature.notification_permission

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leap.basicApp.network.ApiService
import com.leap.basicApp.network.RetrofitClient
import kotlinx.coroutines.launch

class NotificationVM(
    private val apiService: ApiService = RetrofitClient.instance
) : ViewModel() {

    fun getUserList() {
        viewModelScope.launch {
            try {
                val response = apiService.getUsers()
                println("====> NotificationVM getUserList $response")
            } catch (e: Exception) {
                println("====> NotificationVM error: ${e.message}")
            }
        }
    }

    init {
        getUserList()
    }
}
