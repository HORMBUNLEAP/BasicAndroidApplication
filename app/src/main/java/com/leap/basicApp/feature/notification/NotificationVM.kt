package com.leap.basicApp.feature.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leap.basicApp.network.ApiService
import com.leap.basicApp.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotificationVM(
    private val apiService: ApiService = RetrofitClient.instance
) : ViewModel() {

    private val _notificationCount = MutableStateFlow(0)
    val notificationCount: StateFlow<Int> = _notificationCount.asStateFlow()

    init {
        getUserList()
    }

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

    fun incrementNotificationCount() {
        _notificationCount.update { it + 1 }
    }

    fun resetNotificationCount() {
        _notificationCount.value = 0
    }
}
