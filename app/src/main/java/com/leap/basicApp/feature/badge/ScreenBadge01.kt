package com.leap.basicApp.feature.badge

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenBadge01(
    onBack: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = { Text("Badge Component") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Material3 Badge Examples",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            // Notifications
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Notifications", modifier = Modifier.weight(1f), fontSize = 16.sp)
                BadgedBox(badge = { Badge { Text("12") } }) {
                    Icon(Icons.Default.Notifications, contentDescription = null, modifier = Modifier.size(32.dp))
                }
            }

            // Cart
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Shopping Cart", modifier = Modifier.weight(1f), fontSize = 16.sp)
                BadgedBox(badge = { Badge(containerColor = Color(0xFFE91E63)) { Text("3") } }) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null, modifier = Modifier.size(32.dp))
                }
            }

            // Messages
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Messages", modifier = Modifier.weight(1f), fontSize = 16.sp)
                BadgedBox(badge = { Badge(containerColor = Color(0xFF4CAF50)) { Text("99+") } }) {
                    Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(32.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Dot Badge (no number)", fontSize = 16.sp)
            BadgedBox(badge = { Badge() }) {
                Icon(Icons.Default.Notifications, contentDescription = null, modifier = Modifier.size(40.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenBadge01Preview() {
    ScreenBadge01()
}