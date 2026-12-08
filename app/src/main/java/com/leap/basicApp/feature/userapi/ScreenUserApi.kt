package com.leap.basicApp.feature.userapi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leap.basicApp.R
import com.leap.basicApp.model.BaseUiState
import com.leap.basicApp.model.response.UserApiResponse
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenUserApi(
    userApiVM: UserApiVM = viewModel(),
    onBack: () -> Unit = {}
) {
    val uiState by userApiVM.userListUiState.collectAsStateWithLifecycle()
    val createUserUiState by userApiVM.createUserState.collectAsStateWithLifecycle()
    val updateUserUiState by userApiVM.updateUserState.collectAsStateWithLifecycle()
    val deleteUserUiState by userApiVM.deleteUserState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    var isCreateSheet by remember { mutableStateOf(false) }
    var editingUser by remember { mutableStateOf<UserApiResponse?>(null) }
    var deletingUser by remember { mutableStateOf<UserApiResponse?>(null) }

    // Save or Update user function
    fun saveUser() {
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
                val currentEditingUser = editingUser
                if (currentEditingUser != null) {
                    userApiVM.updateUser(
                        id = currentEditingUser.id,
                        name = name.trim(),
                        age = ageNumber
                    )
                } else {
                    userApiVM.createUser(
                        name = name.trim(),
                        age = ageNumber
                    )
                }
            }
        }
    }

    // Handle create user response
    LaunchedEffect(createUserUiState) {
        when (val state = createUserUiState) {
            is BaseUiState.Success -> {
                name = ""
                age = ""
                errorMessage = ""
                isCreateSheet = false
                userApiVM.resetCreateUserState()
                coroutineScope.launch {
                    snackbarHostState.showSnackbar("User created successfully")
                }
            }

            is BaseUiState.Error -> {
                errorMessage = state.message
            }

            is BaseUiState.ErrorWithException -> {
                errorMessage = state.message
            }

            else -> {}
        }
    }

    // Handle update user response
    LaunchedEffect(updateUserUiState) {
        when (val state = updateUserUiState) {
            is BaseUiState.Success -> {
                name = ""
                age = ""
                errorMessage = ""
                isCreateSheet = false
                editingUser = null
                userApiVM.resetUpdateUserState()
                coroutineScope.launch {
                    snackbarHostState.showSnackbar("User updated successfully")
                }
            }

            is BaseUiState.Error -> {
                errorMessage = state.message
            }

            is BaseUiState.ErrorWithException -> {
                errorMessage = state.message
            }

            else -> {}
        }
    }

    // Handle delete user response
    LaunchedEffect(deleteUserUiState) {
        when (val state = deleteUserUiState) {
            is BaseUiState.Success -> {
                userApiVM.resetDeleteUserState()
                coroutineScope.launch {
                    snackbarHostState.showSnackbar("Delete successful")
                }
            }

            is BaseUiState.Error -> {
                val errorMsg = state.message
                userApiVM.resetDeleteUserState()
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(errorMsg)
                }
            }

            is BaseUiState.ErrorWithException -> {
                val errorMsg = state.message
                userApiVM.resetDeleteUserState()
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(errorMsg)
                }
            }

            else -> {}
        }
    }

    Scaffold(
        modifier = Modifier.navigationBarsPadding(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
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
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingUser = null
                    name = ""
                    age = ""
                    errorMessage = ""
                    isCreateSheet = true
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.outline_add_24),
                    contentDescription = "Add user"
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
            Box(
                modifier = Modifier.fillMaxSize(),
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

                            Spacer(modifier = Modifier.height(8.dp))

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

                            Spacer(modifier = Modifier.height(8.dp))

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
                                    var isMenuExpanded by remember { mutableStateOf(false) }

                                    UserItemCard(
                                        user = user,
                                        trailingIcon = {
                                            Box {
                                                IconButton(
                                                    onClick = { isMenuExpanded = true }
                                                ) {
                                                    Icon(
                                                        painter = painterResource(R.drawable.icon_more),
                                                        contentDescription = "more"
                                                    )
                                                }
                                                DropdownMenu(
                                                    expanded = isMenuExpanded,
                                                    onDismissRequest = { isMenuExpanded = false }
                                                ) {
                                                    DropdownMenuItem(
                                                        text = { Text("Update") },
                                                        onClick = {
                                                            isMenuExpanded = false
                                                            editingUser = user
                                                            name = user.name
                                                            age = user.age.toString()
                                                            errorMessage = ""
                                                            isCreateSheet = true
                                                        }
                                                    )
                                                    DropdownMenuItem(
                                                        text = { Text("Delete") },
                                                        onClick = {
                                                            isMenuExpanded = false
                                                            deletingUser = user
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    )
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

        // Delete Confirmation Dialog
        val targetDeleteUser = deletingUser
        if (targetDeleteUser != null) {
            AlertDialog(
                onDismissRequest = { deletingUser = null },
                title = { Text("Delete User") },
                text = { Text("Are you sure you want to delete ${targetDeleteUser.name}?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val idToDelete = targetDeleteUser.id
                            deletingUser = null
                            userApiVM.deleteUser(idToDelete)
                        }
                    ) {
                        Text("Delete", color = MaterialTheme.colorScheme.error)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { deletingUser = null }) {
                        Text("Cancel")
                    }
                }
            )
        }

        // Create / Update Bottom Sheet
        if (isCreateSheet) {
            ModalBottomSheet(
                onDismissRequest = {
                    isCreateSheet = false
                    editingUser = null
                    userApiVM.resetCreateUserState()
                    userApiVM.resetUpdateUserState()
                }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = if (editingUser != null) "Update User" else "Create New User",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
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

                    OutlinedTextField(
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

                    Spacer(modifier = Modifier.height(16.dp))

                    val isBusy = createUserUiState is BaseUiState.Loading || updateUserUiState is BaseUiState.Loading

                    FilledTonalButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        enabled = !isBusy,
                        onClick = {
                            saveUser()
                        }
                    ) {
                        if (isBusy) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text(if (editingUser != null) "Update User" else "Create User")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserItemCard(
    user: UserApiResponse,
    trailingIcon: @Composable () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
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
            trailingIcon()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenUserApiPreview() {
    ScreenUserApi()
}
