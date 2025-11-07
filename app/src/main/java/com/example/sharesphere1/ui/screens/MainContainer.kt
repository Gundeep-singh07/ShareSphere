package com.example.sharesphere1.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.sharesphere1.data.local.database.entities.User
import com.example.sharesphere1.data.repository.AuthRepository
import com.example.sharesphere1.data.repository.MainRepository
import com.example.sharesphere1.ui.components.BottomNavigationBar
import com.example.sharesphere1.ui.theme.PureBlack
import kotlinx.coroutines.launch

@Composable
fun MainContainer(
    userName: String = "Alex",
    onLogout: () -> Unit = {},
    authRepository: AuthRepository,
    mainRepository: MainRepository
) {
    var currentRoute by remember { mutableStateOf("home") }
    var currentUser by remember { mutableStateOf<User?>(null) }
    var userId by remember { mutableStateOf(1) }
    val scope = rememberCoroutineScope()

    // Load current user data
    LaunchedEffect(Unit) {
        currentUser = authRepository.getCurrentUser()
        userId = currentUser?.id ?: 1
    }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                selectedRoute = currentRoute,
                onNavigate = { route -> currentRoute = route }
            )
        },
        containerColor = PureBlack
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(PureBlack)
                .padding(paddingValues)
        ) {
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
                        userId = userId,
                        mainRepository = mainRepository,
                        onNavigate = { currentRoute = it }
                    )
                    "create" -> CreateScreen(
                        userId = userId,
                        mainRepository = mainRepository,
                        onNavigate = { currentRoute = it }
                    )
                    "lend" -> LendScreen(
                        userId = userId,
                        mainRepository = mainRepository,
                        onNavigate = { currentRoute = it }
                    )
                    "community" -> CommunityScreen(
                        mainRepository = mainRepository,
                        onNavigate = { currentRoute = it }
                    )
                    "messages" -> MessagesScreen(
                        onNavigate = { currentRoute = it }
                    )
                    "notifications" -> NotificationsScreen(
                        onNavigate = { currentRoute = it }
                    )
                    "profile" -> ProfileScreen(
                        userName = userName,
                        onNavigate = { currentRoute = it },
                        onLogout = onLogout
                    )
                    "edit_profile" -> {
                        if (currentUser != null) {
                            EditProfileScreen(
                                currentUser = currentUser!!,
                                onNavigate = { currentRoute = it },
                                onUpdateProfile = { name, password ->
                                    authRepository.updateProfile(name, password).also {
                                        if (it.isSuccess) {
                                            scope.launch {
                                                currentUser = authRepository.getCurrentUser()
                                            }
                                        }
                                    }
                                }
                            )
                        }
                    }
                    "settings" -> SettingsScreen(
                        onNavigate = { currentRoute = it },
                        onBack = { currentRoute = "profile" }
                    )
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