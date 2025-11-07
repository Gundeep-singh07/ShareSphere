package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharesphere1.data.local.database.entities.User
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    currentUser: User,
    onNavigate: (String) -> Unit = {},
    onUpdateProfile: suspend (String, String) -> Result<Unit>
) {
    var name by remember { mutableStateOf(currentUser.name) }
    var currentPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var showCurrentPassword by remember { mutableStateOf(false) }
    var showNewPassword by remember { mutableStateOf(false) }
    var showConfirmPassword by remember { mutableStateOf(false) }

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var successMessage by remember { mutableStateOf("") }

    var isVisible by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        isVisible = true
    }

    LaunchedEffect(errorMessage, successMessage) {
        if (errorMessage.isNotEmpty() || successMessage.isNotEmpty()) {
            delay(3000)
            errorMessage = ""
            successMessage = ""
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .statusBarsPadding()
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = GentleLavender.copy(alpha = 0.95f),
            shadowElevation = 8.dp
        ) {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Edit Profile",
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftCharcoal
                        )
                        Text(
                            text = "Update your information",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftCharcoal.copy(alpha = 0.6f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { onNavigate("profile") }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = SoftCharcoal
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GentleLavender.copy(alpha = 0.95f)
                )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Profile Avatar
            AnimatedVisibility(
                visible = isVisible,
                enter = scaleIn(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                ) + fadeIn()
            ) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    GentleLavender.copy(alpha = 0.6f),
                                    SoftMintGreen.copy(alpha = 0.6f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = name.firstOrNull()?.uppercase() ?: "U",
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        color = WarmOffWhite
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Messages
            AnimatedVisibility(
                visible = errorMessage.isNotEmpty(),
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    color = BlushPink.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Error,
                            contentDescription = null,
                            tint = BlushPink,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = errorMessage,
                            color = WarmOffWhite,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            AnimatedVisibility(
                visible = successMessage.isNotEmpty(),
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    color = SoftMintGreen.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = SoftMintGreen,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = successMessage,
                            color = WarmOffWhite,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            // Name Field
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                leadingIcon = {
                    Icon(Icons.Default.Person, contentDescription = null)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GentleLavender,
                    focusedLabelColor = GentleLavender,
                    focusedLeadingIconColor = GentleLavender,
                    unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                    unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                    unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                    focusedTextColor = WarmOffWhite,
                    unfocusedTextColor = WarmOffWhite,
                    cursorColor = GentleLavender
                ),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Divider
            Text(
                text = "Change Password (Optional)",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = WarmOffWhite.copy(alpha = 0.7f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )

            // Current Password Field
            OutlinedTextField(
                value = currentPassword,
                onValueChange = { currentPassword = it },
                label = { Text("Current Password") },
                leadingIcon = {
                    Icon(Icons.Default.Lock, contentDescription = null)
                },
                trailingIcon = {
                    IconButton(onClick = { showCurrentPassword = !showCurrentPassword }) {
                        Icon(
                            imageVector = if (showCurrentPassword) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (showCurrentPassword) "Hide password" else "Show password"
                        )
                    }
                },
                visualTransformation = if (showCurrentPassword) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SkyBlue,
                    focusedLabelColor = SkyBlue,
                    focusedLeadingIconColor = SkyBlue,
                    focusedTrailingIconColor = SkyBlue,
                    unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                    unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                    unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                    unfocusedTrailingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                    focusedTextColor = WarmOffWhite,
                    unfocusedTextColor = WarmOffWhite,
                    cursorColor = SkyBlue
                ),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // New Password Field
            OutlinedTextField(
                value = newPassword,
                onValueChange = { newPassword = it },
                label = { Text("New Password") },
                leadingIcon = {
                    Icon(Icons.Default.VpnKey, contentDescription = null)
                },
                trailingIcon = {
                    IconButton(onClick = { showNewPassword = !showNewPassword }) {
                        Icon(
                            imageVector = if (showNewPassword) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (showNewPassword) "Hide password" else "Show password"
                        )
                    }
                },
                visualTransformation = if (showNewPassword) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SoftMintGreen,
                    focusedLabelColor = SoftMintGreen,
                    focusedLeadingIconColor = SoftMintGreen,
                    focusedTrailingIconColor = SoftMintGreen,
                    unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                    unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                    unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                    unfocusedTrailingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                    focusedTextColor = WarmOffWhite,
                    unfocusedTextColor = WarmOffWhite,
                    cursorColor = SoftMintGreen
                ),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Confirm Password Field
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Confirm New Password") },
                leadingIcon = {
                    Icon(Icons.Default.CheckCircle, contentDescription = null)
                },
                trailingIcon = {
                    IconButton(onClick = { showConfirmPassword = !showConfirmPassword }) {
                        Icon(
                            imageVector = if (showConfirmPassword) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (showConfirmPassword) "Hide password" else "Show password"
                        )
                    }
                },
                visualTransformation = if (showConfirmPassword) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BlushPink,
                    focusedLabelColor = BlushPink,
                    focusedLeadingIconColor = BlushPink,
                    focusedTrailingIconColor = BlushPink,
                    unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                    unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                    unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                    unfocusedTrailingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                    focusedTextColor = WarmOffWhite,
                    unfocusedTextColor = WarmOffWhite,
                    cursorColor = BlushPink
                ),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Save Button
            Button(
                onClick = {
                    isLoading = true
                    errorMessage = ""
                    successMessage = ""

                    // Validation
                    if (name.isBlank()) {
                        errorMessage = "Name cannot be empty"
                        isLoading = false
                        return@Button
                    }

                    // If user wants to change password
                    if (currentPassword.isNotEmpty() || newPassword.isNotEmpty() || confirmPassword.isNotEmpty()) {
                        if (currentPassword != currentUser.password) {
                            errorMessage = "Current password is incorrect"
                            isLoading = false
                            return@Button
                        }
                        if (newPassword.length < 6) {
                            errorMessage = "New password must be at least 6 characters"
                            isLoading = false
                            return@Button
                        }
                        if (newPassword != confirmPassword) {
                            errorMessage = "Passwords do not match"
                            isLoading = false
                            return@Button
                        }
                    }

                    // Call update function with coroutine scope
                    scope.launch {
                        val passwordToUpdate = if (newPassword.isNotEmpty()) newPassword else currentUser.password
                        val result = onUpdateProfile(name.trim(), passwordToUpdate)

                        isLoading = false
                        if (result.isSuccess) {
                            successMessage = "Profile updated successfully!"
                            delay(1500)
                            onNavigate("profile")
                        } else {
                            errorMessage = result.exceptionOrNull()?.message ?: "Update failed"
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = !isLoading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = GentleLavender,
                    contentColor = WarmOffWhite,
                    disabledContainerColor = GentleLavender.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(28.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 6.dp
                )
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = WarmOffWhite,
                        strokeWidth = 2.dp
                    )
                } else {
                    Icon(
                        Icons.Default.Save,
                        contentDescription = "Save",
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Save Changes",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Cancel Button
            OutlinedButton(
                onClick = { onNavigate("profile") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = !isLoading,
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = WarmOffWhite
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = "Cancel",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}