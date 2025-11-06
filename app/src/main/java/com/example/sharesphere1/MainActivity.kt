package com.example.sharesphere1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.sharesphere1.data.local.database.AppDatabase
import com.example.sharesphere1.data.local.preferences.UserPreferences
import com.example.sharesphere1.data.repository.AuthRepository
import com.example.sharesphere1.ui.navigation.NavGraph
import com.example.sharesphere1.ui.navigation.Screen
import com.example.sharesphere1.ui.theme.ShareSphereTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var authRepository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Database and Repository
        val database = AppDatabase.getDatabase(applicationContext)
        val userPreferences = UserPreferences(applicationContext)
        authRepository = AuthRepository(database.userDao(), userPreferences)

        setContent {
            ShareSphereTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Check if user is logged in
                    val isLoggedIn by authRepository.isLoggedIn.collectAsState(initial = false)
                    val userName by authRepository.currentUserName.collectAsState(initial = "User")

                    NavGraph(
                        authRepository = authRepository,
                        startDestination = if (isLoggedIn) Screen.Main.route else Screen.Welcome.route, // Changed from Screen.Home to Screen.Main
                        userName = userName,
                        onLogout = {
                            CoroutineScope(Dispatchers.IO).launch {
                                authRepository.logout()
                            }
                        }
                    )
                }
            }
        }
    }
}