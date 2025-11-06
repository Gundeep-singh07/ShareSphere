package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.sharesphere1.ui.components.BottomNavigationBar
import com.example.sharesphere1.ui.theme.*

@Composable
fun MainContainer(
    userName: String = "Alex",
    onLogout: () -> Unit = {}
) {
    var currentRoute by remember { mutableStateOf("home") }

    Scaffold(
        bottomBar = {
            // Show bottom nav only for main screens
            if (currentRoute in listOf("home", "borrow", "create", "lend", "community")) {
                BottomNavigationBar(
                    selectedRoute = currentRoute,
                    onNavigate = { route -> currentRoute = route }
                )
            }
        },
        containerColor = PureBlack // Black background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(PureBlack) // Ensure background is black
                .padding(paddingValues)
        ) {
            // Screen transitions with crossfade
            Crossfade(
                targetState = currentRoute,
                animationSpec = tween(300),
                label = "screen_transition"
            ) { route ->
                when (route) {
                    "home" -> HomeScreen(
                        userName = userName,
                        onLogout = onLogout,
                        onNavigate = { currentRoute = it }
                    )
                    "borrow" -> BorrowScreen(
                        onNavigate = { currentRoute = it }
                    )
                    "create" -> CreateScreen(
                        onNavigate = { currentRoute = it }
                    )
                    "lend" -> LendScreen(
                        onNavigate = { currentRoute = it }
                    )
                    "community" -> CommunityScreen(
                        onNavigate = { currentRoute = it }
                    )
                    "profile" -> ProfileScreen(
                        userName = userName,
                        onNavigate = { currentRoute = it },
                        onLogout = onLogout
                    )
                    "settings" -> SettingsScreen(
                        onNavigate = { currentRoute = it },
                        onBack = { currentRoute = "profile" }
                    )
                    // Add more routes as needed
                    else -> HomeScreen(
                        userName = userName,
                        onLogout = onLogout,
                        onNavigate = { currentRoute = it }
                    )
                }
            }
        }
    }
}