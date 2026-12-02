package com.leap.basicApp.feature.userapi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leap.basicApp.model.BaseUiState
import com.leap.basicApp.model.response.UserApiResponse
import com.leap.basicApp.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserApiVM: ViewModel() {
    private val _userListUiState: MutableStateFlow<BaseUiState<List<UserApiResponse>>>
    = MutableStateFlow(BaseUiState.None)
    val userListUiState = _userListUiState.asStateFlow()

    fun getUserList(){
        viewModelScope.launch {
            _userListUiState.value = BaseUiState.Loading
            try {
                val response = RetrofitClient.instance.getUsers()

                if (response.isSuccessful){
                    val userList = response.body() ?: emptyList()
                    _userListUiState.value = BaseUiState.Success(userList)
                } else {
                    _userListUiState.value = BaseUiState.Error("Error ${response.code()}: ${response.message()}")
                }

            } catch (e: Exception){
                e.printStackTrace()
                _userListUiState.value = BaseUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }

    init {
        getUserList()
    }
}