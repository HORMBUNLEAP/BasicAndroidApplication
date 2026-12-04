package com.leap.basicApp.feature.userapi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leap.basicApp.R
import com.leap.basicApp.model.BaseUiState
import com.leap.basicApp.model.response.UserApiResponse
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenUserApi(
    userApiVM: UserApiVM = viewModel(),
    onBack: () -> Unit = {}
) {
    val uiState by userApiVM.userListUiState.collectAsStateWithLifecycle()
    val createUserUiState by userApiVM.createUserState.collectAsStateWithLifecycle()

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    // Create user function
    fun createUser() {
        val ageNumber = age.toIntOrNull()

        when {
            name.isBlank() -> {
                errorMessage = "Please enter user name"
            }

            ageNumber == null || ageNumber <= 0 -> {
                errorMessage = "Please enter a valid age"
            }

            else -> {
                errorMessage = ""
                userApiVM.createUser(
                    name = name.trim(),
                    age = age.toInt()
                )
            }
        }
    }

    // Handle create user response
    LaunchedEffect(createUserUiState) {
        when (createUserUiState) {
            is BaseUiState.Success -> {
                name = ""
                age = ""
                userApiVM.getUserList()
            }

            else -> {}
        }
    }

    Scaffold(
        modifier = Modifier.navigationBarsPadding(),

        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text("User API List")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    navigationIconContentColor = colorResource(R.color.purple_700)
                )
            )
        },

        bottomBar = {
            FilledTonalButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(56.dp),
                onClick = {
                    createUser()
                },
                enabled = createUserUiState !is BaseUiState.Loading
            ) {
                Text("Create User")
            }
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    userApiVM.getUserList()
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.outline_add_24),
                    contentDescription = "Refresh users"
                )
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // User input form
            Text(
                text = "Create New User",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            TextField(
                value = name,
                onValueChange = {
                    name = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("User Name") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = age,
                onValueChange = {
                    age = it.filter { char -> char.isDigit() }
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Age") },
                singleLine = true
            )

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "User List",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            // User list
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (val state = uiState) {

                    is BaseUiState.Loading -> {
                        CircularProgressIndicator()
                    }

                    is BaseUiState.Error -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = state.message,
                                color = MaterialTheme.colorScheme.error
                            )

                            Button(
                                onClick = {
                                    userApiVM.getUserList()
                                }
                            ) {
                                Text("Retry")
                            }
                        }
                    }

                    is BaseUiState.ErrorWithException -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = state.message,
                                color = MaterialTheme.colorScheme.error
                            )

                            Button(
                                onClick = {
                                    userApiVM.getUserList()
                                }
                            ) {
                                Text("Retry")
                            }
                        }
                    }

                    is BaseUiState.Success -> {
                        val users = state.data

                        if (users.isEmpty()) {
                            Text("No users found.")
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(users) { user ->
                                    UserItemCard(user = user)
                                }
                            }
                        }
                    }

                    BaseUiState.None -> {
                        Text("No Data")
                    }
                }
            }
        }
    }
}

@Composable
fun UserItemCard(user: UserApiResponse) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "ID: ${user.id}",
                style = MaterialTheme.typography.labelMedium
            )

            Text(
                text = "Name: ${user.name}",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Age: ${user.age}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenUserApiPreview() {
    ScreenUserApi()
}
