package com.example.sharesphere1.data.repository

import com.example.sharesphere1.data.local.database.dao.UserDao
import com.example.sharesphere1.data.local.database.entities.User
import com.example.sharesphere1.data.local.preferences.UserPreferences
import kotlinx.coroutines.flow.Flow

class AuthRepository(
    private val userDao: UserDao,
    private val userPreferences: UserPreferences
) {

    // Login
    suspend fun login(email: String, password: String): Result<User> {
        return try {
            val user = userDao.login(email.trim(), password)
            if (user != null) {
                userPreferences.saveLoginState(user.id, user.email, user.name)
                Result.success(user)
            } else {
                Result.failure(Exception("Invalid email or password"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Signup
    suspend fun signup(name: String, email: String, password: String): Result<User> {
        return try {
            // Check if user already exists
            val existingUser = userDao.getUserByEmail(email.trim())
            if (existingUser != null) {
                return Result.failure(Exception("Email already registered"))
            }

            // Validate inputs
            if (name.isBlank()) {
                return Result.failure(Exception("Name cannot be empty"))
            }
            if (email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                return Result.failure(Exception("Invalid email address"))
            }
            if (password.length < 6) {
                return Result.failure(Exception("Password must be at least 6 characters"))
            }

            // Create new user
            val user = User(
                name = name.trim(),
                email = email.trim().lowercase(),
                password = password // In production, hash this!
            )

            val userId = userDao.insertUser(user)
            val insertedUser = user.copy(id = userId.toInt())

            userPreferences.saveLoginState(insertedUser.id, insertedUser.email, insertedUser.name)
            Result.success(insertedUser)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Logout
    suspend fun logout() {
        userPreferences.clearLoginState()
    }

    // Check if logged in
    val isLoggedIn: Flow<Boolean> = userPreferences.isLoggedIn

    val currentUserId: Flow<Int> = userPreferences.userId

    val currentUserName: Flow<String> = userPreferences.userName
}