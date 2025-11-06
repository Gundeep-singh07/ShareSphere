package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.sharesphere1.ui.components.*
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

data class ActivityItem(
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val iconTint: Color,
    val backgroundColor: Color,
    val title: String,
    val userAvatar: String,
    val userName: String,
    val description: String,
    val itemIcon: androidx.compose.ui.graphics.vector.ImageVector? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userName: String,
    onLogout: () -> Unit,
    onNavigate: (String) -> Unit = {}
) {
    val activities = remember {
        listOf(
            ActivityItem(
                icon = Icons.Default.MenuBook,
                iconTint = Color(0xFF1A4D2E),
                backgroundColor = MintBg.copy(alpha = 0.95f),
                title = "Lending: Book",
                userAvatar = "👩",
                userName = "Alex S. is lending",
                description = "\"The Little Prince\"",
                itemIcon = Icons.Default.LocalMall
            ),
            ActivityItem(
                icon = Icons.Default.Blender,
                iconTint = Color(0xFF8B4F47),
                backgroundColor = PeachBg.copy(alpha = 0.95f),
                title = "Need: Mixer",
                userAvatar = "👨",
                userName = "Ben R. needs a stand mixer",
                description = "for a cake!",
                itemIcon = Icons.Default.Blender
            ),
            ActivityItem(
                icon = Icons.Default.SelfImprovement,
                iconTint = Color(0xFF6B5B95),
                backgroundColor = LightBlueBg.copy(alpha = 0.95f),
                title = "Event in the Park 🏛️",
                userAvatar = "👩",
                userName = "Yoga with Lisa – Sat 9 AM",
                description = "",
                itemIcon = null
            ),
            ActivityItem(
                icon = Icons.Default.Book,
                iconTint = Color(0xFF2E5266),
                backgroundColor = LightLavenderBg.copy(alpha = 0.95f),
                title = "Borrow Request",
                userAvatar = "👦",
                userName = "Tom H. looking for",
                description = "Power drill for weekend project",
                itemIcon = Icons.Default.Build
            ),
            ActivityItem(
                icon = Icons.Default.Celebration,
                iconTint = Color(0xFFD4AF37),
                backgroundColor = PeachBg.copy(alpha = 0.9f),
                title = "Community Event",
                userAvatar = "🎉",
                userName = "Block Party - Sunday 2 PM",
                description = "Bring your favorite dish!",
                itemIcon = null
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack) // Black background
            .statusBarsPadding()
    ) {
        // Custom Header with Profile Button
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = LightLavenderBg.copy(alpha = 0.95f),
            shadowElevation = 8.dp
        ) {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ShareSphere",
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftCharcoal
                        )
                        Text(
                            text = "Share. Connect. Thrive.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftCharcoal.copy(alpha = 0.6f)
                        )
                    }
                },
                actions = {
                    // Notifications Icon
                    IconButton(onClick = { /* Handle notifications */ }) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Color(0xFF1A4D2E)
                        )
                    }
                    // Profile Icon
                    IconButton(onClick = { onNavigate("profile") }) {
                        Surface(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape),
                            color = GentleLavender
                        ) {
                            Box(
                                contentAlignment = androidx.compose.ui.Alignment.Center
                            ) {
                                Text(
                                    text = userName.firstOrNull()?.uppercase() ?: "U",
                                    color = WarmOffWhite,
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = LightLavenderBg.copy(alpha = 0.95f)
                )
            )
        }

        // Content with staggered animation
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(PureBlack), // Black background
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            itemsIndexed(activities) { index, activity ->
                var isVisible by remember { mutableStateOf(false) }

                LaunchedEffect(Unit) {
                    delay(index * 100L) // Staggered animation
                    isVisible = true
                }

                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInHorizontally(
                        initialOffsetX = { it },
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    ) + fadeIn()
                ) {
                    ActivityCard(
                        icon = activity.icon,
                        iconTint = activity.iconTint,
                        backgroundColor = activity.backgroundColor,
                        title = activity.title,
                        userAvatar = activity.userAvatar,
                        userName = activity.userName,
                        description = activity.description,
                        itemIcon = activity.itemIcon,
                        onClick = { /* Handle click */ }
                    )
                }
            }
        }
    }
}