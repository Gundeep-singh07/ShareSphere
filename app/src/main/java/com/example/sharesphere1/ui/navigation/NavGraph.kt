package com.example.sharesphere1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sharesphere1.data.repository.AuthRepository
import com.example.sharesphere1.data.repository.MainRepository
import com.example.sharesphere1.ui.screens.*

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Main : Screen("main")
}

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    authRepository: AuthRepository,
    mainRepository: MainRepository,
    startDestination: String = Screen.Welcome.route,
    userName: String,
    onLogout: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Welcome Screen
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStartedClick = {
                    navController.navigate(Screen.Signup.route)
                },
                onLoginClick = {
                    navController.navigate(Screen.Login.route)
                },
                onEmergencyClick = {
                    // Handle emergency alerts
                }
            )
        }

        // Login Screen
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onNavigateToSignup = {
                    navController.navigate(Screen.Signup.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onLogin = { email, password ->
                    authRepository.login(email, password).map { true }
                }
            )
        }

        // Signup Screen
        composable(Screen.Signup.route) {
            SignupScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Signup.route) { inclusive = true }
                    }
                },
                onSignup = { name, email, password ->
                    authRepository.signup(name, email, password).map { true }
                }
            )
        }

        // Main Container with Bottom Navigation
        composable(Screen.Main.route) {
            MainContainer(
                userName = userName,
                onLogout = {
                    onLogout()
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                authRepository = authRepository,
                mainRepository = mainRepository
            )
        }
    }
}