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
import com.example.sharesphere1.data.repository.MainRepository
import com.example.sharesphere1.ui.navigation.NavGraph
import com.example.sharesphere1.ui.navigation.Screen
import com.example.sharesphere1.ui.theme.ShareSphereTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var authRepository: AuthRepository
    private lateinit var mainRepository: MainRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Database
        val database = AppDatabase.getDatabase(applicationContext)
        val userPreferences = UserPreferences(applicationContext)

        // Initialize Repositories
        authRepository = AuthRepository(database.userDao(), userPreferences)
        mainRepository = MainRepository(
            itemDao = database.itemDao(),
            borrowRequestDao = database.borrowRequestDao(),
            eventDao = database.eventDao(),
            announcementDao = database.announcementDao(),
            eventParticipantDao = database.eventParticipantDao()
        )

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
                        mainRepository = mainRepository,
                        startDestination = if (isLoggedIn) Screen.Main.route else Screen.Welcome.route,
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