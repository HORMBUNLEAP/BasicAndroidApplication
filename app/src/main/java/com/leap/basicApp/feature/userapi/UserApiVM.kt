package com.leap.basicApp.feature.userapi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leap.basicApp.model.BaseUiState
import com.leap.basicApp.model.request.UserApiRequest
import com.leap.basicApp.model.response.CreateUserResponse
import com.leap.basicApp.model.response.UserApiResponse
import com.leap.basicApp.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserApiVM : ViewModel() {
    private val _userListUiState: MutableStateFlow<BaseUiState<List<UserApiResponse>>> =
        MutableStateFlow(BaseUiState.None)
    val userListUiState = _userListUiState.asStateFlow()

    private val _createUserUiState: MutableStateFlow<BaseUiState<CreateUserResponse>> =
        MutableStateFlow(BaseUiState.None)
    val createUserState = _createUserUiState.asStateFlow()

    fun getUserList() {
        viewModelScope.launch {
            _userListUiState.value = BaseUiState.Loading
            try {
                val response = RetrofitClient.instance.getUsers()

                if (response.isSuccessful) {
                    val userList = response.body() ?: emptyList()
                    _userListUiState.value = BaseUiState.Success(userList)
                } else {
                    _userListUiState.value =
                        BaseUiState.Error("Error ${response.code()}: ${response.message()}")
                }

            } catch (e: Exception) {
                e.printStackTrace()
                _userListUiState.value = BaseUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun createUser(name: String, age: Int) {

        viewModelScope.launch {
            try {
                _createUserUiState.emit(BaseUiState.Loading)
                val body = UserApiRequest(name = name, age = age)
                val response = RetrofitClient.instance.createUser(body)
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.data != null){
                        _createUserUiState.emit(
                            BaseUiState.Success(body)
                        )
                    }

                }else{
                    _createUserUiState.emit(BaseUiState.Error(response.message()))
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _createUserUiState.emit(BaseUiState.ErrorWithException(e.message ?:"Unknown Error"))
            }
        }
    }

    init {
        getUserList()
    }
}
