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

    private val _updateUserUiState: MutableStateFlow<BaseUiState<UserApiResponse>> =
        MutableStateFlow(BaseUiState.None)
    val updateUserState = _updateUserUiState.asStateFlow()

    private val _deleteUserUiState: MutableStateFlow<BaseUiState<Unit>> =
        MutableStateFlow(BaseUiState.None)
    val deleteUserState = _deleteUserUiState.asStateFlow()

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
                _createUserUiState.value = BaseUiState.Loading
                val body = UserApiRequest(name = name, age = age)
                val response = RetrofitClient.instance.createUser(body)
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    if (responseBody != null) {
                        _createUserUiState.value = BaseUiState.Success(responseBody)
                        getUserList()
                    } else {
                        _createUserUiState.value = BaseUiState.Error("Empty response body")
                    }
                } else {
                    _createUserUiState.value =
                        BaseUiState.Error("Error ${response.code()}: ${response.message()}")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _createUserUiState.value =
                    BaseUiState.ErrorWithException(e.message ?: "Unknown Error")
            }
        }
    }

    fun updateUser(id: Int, name: String, age: Int) {
        viewModelScope.launch {
            try {
                _updateUserUiState.value = BaseUiState.Loading
                val body = UserApiRequest(id = id, name = name, age = age)
                val response = RetrofitClient.instance.updateUser(id, body)
                if (response.isSuccessful) {
                    val updatedUser = response.body() ?: UserApiResponse(id, name, age)
                    _updateUserUiState.value = BaseUiState.Success(updatedUser)
                    getUserList()
                } else {
                    _updateUserUiState.value =
                        BaseUiState.Error("Error ${response.code()}: ${response.message()}")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _updateUserUiState.value =
                    BaseUiState.ErrorWithException(e.message ?: "Unknown Error")
            }
        }
    }

    fun deleteUser(id: Int) {
        viewModelScope.launch {
            try {
                _deleteUserUiState.value = BaseUiState.Loading
                val response = RetrofitClient.instance.deleteUser(id)
                if (response.isSuccessful) {
                    _deleteUserUiState.value = BaseUiState.Success(Unit)
                    getUserList()
                } else {
                    _deleteUserUiState.value =
                        BaseUiState.Error("Error ${response.code()}: ${response.message()}")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _deleteUserUiState.value =
                    BaseUiState.ErrorWithException(e.message ?: "Unknown Error")
            }
        }
    }

    fun resetCreateUserState() {
        _createUserUiState.value = BaseUiState.None
    }

    fun resetUpdateUserState() {
        _updateUserUiState.value = BaseUiState.None
    }

    fun resetDeleteUserState() {
        _deleteUserUiState.value = BaseUiState.None
    }

    init {
        getUserList()
    }
}
