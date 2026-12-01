package com.leap.basicApp.feature.notification_permission

import android.Manifest
import android.content.Context
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.leap.basicApp.R
import com.leap.basicApp.componant.ScreenSnackBar
import kotlinx.coroutines.launch
import android.app.NotificationManager
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.leap.basicApp.feature.notification.NotificationVM


@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun ScreenNotificationPermission(
    notificationVM: NotificationVM = viewModel(),
    onBack:() -> Unit
) {
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {isGranted ->
        if(isGranted){
            Toast.makeText(context, "Permission Granted", Toast.LENGTH_SHORT).show()

        }else{
            Toast.makeText(context, "Permission Denied", Toast.LENGTH_SHORT).show()
        }

    }
    LaunchedEffect(Unit){
        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
    }

//    val permissionsState = rememberPermissionState(
//        permission = Manifest.permission.POST_NOTIFICATIONS
//    )
//
//    LaunchedEffect(Unit) {
//        if(permissionsState.status.isGranted){
//            println("Permission is Grant")
//
//        }else{
//            permissionsState.launchPermissionRequest()
//        }
//    }
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back ),
                            contentDescription = ""
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.outline_notifications),
                            contentDescription = ""
                        )
                    }
                },
                title = {
                    Text(
                        text = "Notification Permission "
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    navigationIconContentColor = colorResource(R.color.purple_700),
                )
            )
        },
        bottomBar = {

            Button(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                onClick = {
                    showLocalNotification(
                        context = context,
                        title = "Notification Title",
                        message = "Notification Message"
                    )
                }
            ) { }
        }
    ) {paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
        ) {

        }

    }
}

fun showLocalNotification(context: Context, title: String, message: String) {
    val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    val notification = NotificationCompat.Builder(context, "default_channel_id")
        .setSmallIcon(R.drawable.ic_notification) // must exist
        .setContentTitle(title)
        .setContentText(message)
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setAutoCancel(true)
        .build()

    notificationManager.notify(System.currentTimeMillis().toInt(), notification)
}


@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Preview(showBackground = false)
@Composable
fun ScreenNotificationPermissionPreview(){
    ScreenNotificationPermission(onBack = {})
}