package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharesphere1.ui.components.AppHeader
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

data class SettingsSection(
    val title: String,
    val items: List<SettingItem>
)

data class SettingItem(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val color: Color,
    val hasSwitch: Boolean = false,
    val hasChevron: Boolean = true,
    val switchState: Boolean = false
)

@Composable
fun SettingsScreen(
    onNavigate: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    var notificationsEnabled by remember { mutableStateOf(true) }
    var locationEnabled by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(true) }

    val settingsSections = remember {
        listOf(
            SettingsSection(
                "Preferences",
                listOf(
                    SettingItem(
                        Icons.Default.Notifications,
                        "Notifications",
                        "Enable push notifications",
                        GentleLavender,
                        hasSwitch = true,
                        hasChevron = false,
                        switchState = true
                    ),
                    SettingItem(
                        Icons.Default.LocationOn,
                        "Location",
                        "Share your location",
                        SoftMintGreen,
                        hasSwitch = true,
                        hasChevron = false,
                        switchState = true
                    ),
                    SettingItem(
                        Icons.Default.DarkMode,
                        "Dark Mode",
                        "Use dark theme",
                        SkyBlue,
                        hasSwitch = true,
                        hasChevron = false,
                        switchState = true
                    )
                )
            ),
            SettingsSection(
                "Account",
                listOf(
                    SettingItem(
                        Icons.Default.Person,
                        "Profile Settings",
                        "Manage your profile info",
                        BlushPink
                    ),
                    SettingItem(
                        Icons.Default.Security,
                        "Privacy & Security",
                        "Control your privacy",
                        GentleLavender
                    ),
                    SettingItem(
                        Icons.Default.Language,
                        "Language",
                        "English",
                        SkyBlue
                    )
                )
            ),
            SettingsSection(
                "Support",
                listOf(
                    SettingItem(
                        Icons.Default.Help,
                        "Help Center",
                        "Get help and support",
                        SoftMintGreen
                    ),
                    SettingItem(
                        Icons.Default.Feedback,
                        "Send Feedback",
                        "Share your thoughts",
                        BlushPink
                    ),
                    SettingItem(
                        Icons.Default.Info,
                        "About",
                        "App version 1.0.0",
                        GentleLavender
                    )
                )
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        AppHeader(
            title = "Settings",
            subtitle = "Customize your experience",
            showNotifications = false
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            settingsSections.forEachIndexed { sectionIndex, section ->
                var isVisible by remember { mutableStateOf(false) }

                LaunchedEffect(Unit) {
                    delay(sectionIndex * 150L)
                    isVisible = true
                }

                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    ) + fadeIn()
                ) {
                    Column {
                        // Section Title
                        Text(
                            text = section.title,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite.copy(alpha = 0.6f),
                            letterSpacing = 1.sp,
                            modifier = Modifier.padding(start = 4.dp, bottom = 12.dp)
                        )

                        // Section Items
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = SoftCharcoal
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 4.dp
                            )
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                section.items.forEachIndexed { index, item ->
                                    SettingItemRow(
                                        item = item,
                                        switchState = when (item.title) {
                                            "Notifications" -> notificationsEnabled
                                            "Location" -> locationEnabled
                                            "Dark Mode" -> darkModeEnabled
                                            else -> item.switchState
                                        },
                                        onSwitchChange = { newState ->
                                            when (item.title) {
                                                "Notifications" -> notificationsEnabled = newState
                                                "Location" -> locationEnabled = newState
                                                "Dark Mode" -> darkModeEnabled = newState
                                            }
                                        },
                                        onClick = {
                                            if (!item.hasSwitch) {
                                                // Handle navigation
                                            }
                                        }
                                    )

                                    if (index < section.items.size - 1) {
                                        HorizontalDivider(
                                            color = WarmOffWhite.copy(alpha = 0.1f),
                                            modifier = Modifier.padding(horizontal = 16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // App Info
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SoftCharcoal.copy(alpha = 0.5f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "ShareSphere",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = GentleLavender
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Version 1.0.0",
                        fontSize = 13.sp,
                        color = WarmOffWhite.copy(alpha = 0.5f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Share. Connect. Thrive.",
                        fontSize = 12.sp,
                        color = WarmOffWhite.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun SettingItemRow(
    item: SettingItem,
    switchState: Boolean = false,
    onSwitchChange: (Boolean) -> Unit = {},
    onClick: () -> Unit = {}
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed && !item.hasSwitch) 0.98f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        color = Color.Transparent,
        onClick = {
            if (!item.hasSwitch) {
                isPressed = true
                onClick()
            }
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = item.color.copy(alpha = 0.2f),
                modifier = Modifier.size(44.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = item.color,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Text Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = WarmOffWhite
                )
                Text(
                    text = item.subtitle,
                    fontSize = 13.sp,
                    color = WarmOffWhite.copy(alpha = 0.6f)
                )
            }

            // Switch or Chevron
            if (item.hasSwitch) {
                Switch(
                    checked = switchState,
                    onCheckedChange = onSwitchChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = WarmOffWhite,
                        checkedTrackColor = item.color,
                        uncheckedThumbColor = WarmOffWhite.copy(alpha = 0.6f),
                        uncheckedTrackColor = SoftCharcoal,
                        uncheckedBorderColor = WarmOffWhite.copy(alpha = 0.3f)
                    )
                )
            } else if (item.hasChevron) {
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = WarmOffWhite.copy(alpha = 0.3f),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }

    LaunchedEffect(isPressed) {
        if (isPressed) {
            delay(100)
            isPressed = false
        }
    }
}