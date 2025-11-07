package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

data class NotificationItem(
    val icon: ImageVector,
    val iconTint: Color,
    val iconBackground: Color,
    val title: String,
    val description: String,
    val timestamp: String,
    val isRead: Boolean = false,
    val backgroundColor: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    onNavigate: (String) -> Unit = {}
) {
    val notifications = remember {
        listOf(
            NotificationItem(
                icon = Icons.Default.Handshake,
                iconTint = Color(0xFF1A4D2E),
                iconBackground = SoftMintGreen.copy(alpha = 0.3f),
                title = "Lending Request Accepted",
                description = "Alex S. accepted your request to borrow \"The Little Prince\"",
                timestamp = "5m ago",
                isRead = false,
                backgroundColor = MintBg.copy(alpha = 0.95f)
            ),
            NotificationItem(
                icon = Icons.Default.ChatBubble,
                iconTint = Color(0xFF6B5B95),
                iconBackground = LightViolet.copy(alpha = 0.3f),
                title = "New Message",
                description = "Ben R. sent you a message about the mixer",
                timestamp = "30m ago",
                isRead = false,
                backgroundColor = LightViolet.copy(alpha = 0.95f)
            ),
            NotificationItem(
                icon = Icons.Default.Event,
                iconTint = Color(0xFF2E5266),
                iconBackground = SkyBlue.copy(alpha = 0.3f),
                title = "Event Reminder",
                description = "Yoga with Lisa starts tomorrow at 9 AM",
                timestamp = "2h ago",
                isRead = false,
                backgroundColor = LightBlueBg.copy(alpha = 0.95f)
            ),
            NotificationItem(
                icon = Icons.Default.LocalMall,
                iconTint = Color(0xFF8B4F47),
                iconBackground = BlushPink.copy(alpha = 0.3f),
                title = "Item Available",
                description = "Tom H.'s power drill is now available for borrowing",
                timestamp = "4h ago",
                isRead = true,
                backgroundColor = PeachBg.copy(alpha = 0.95f)
            ),
            NotificationItem(
                icon = Icons.Default.Celebration,
                iconTint = Color(0xFFD4AF37),
                iconBackground = PeachBg.copy(alpha = 0.3f),
                title = "Community Update",
                description = "Block party details have been updated. Check the event page!",
                timestamp = "6h ago",
                isRead = true,
                backgroundColor = PeachBg.copy(alpha = 0.9f)
            ),
            NotificationItem(
                icon = Icons.Default.Star,
                iconTint = Color(0xFF6B5B95),
                iconBackground = GentleLavender.copy(alpha = 0.3f),
                title = "New Review",
                description = "You received a 5-star review from Sarah K.",
                timestamp = "1d ago",
                isRead = true,
                backgroundColor = LightLavenderBg.copy(alpha = 0.95f)
            ),
            NotificationItem(
                icon = Icons.Default.Group,
                iconTint = Color(0xFFFF69B4),
                iconBackground = BlushPink.copy(alpha = 0.3f),
                title = "New Community Member",
                description = "3 people joined your neighborhood community",
                timestamp = "2d ago",
                isRead = true,
                backgroundColor = PeachBg.copy(alpha = 0.95f)
            )
        )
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
            color = BlushPink.copy(alpha = 0.95f),
            shadowElevation = 8.dp
        ) {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Notifications",
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftCharcoal
                        )
                        Text(
                            text = "${notifications.count { !it.isRead }} unread alerts",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftCharcoal.copy(alpha = 0.6f)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Filter notifications */ }) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = "Filter",
                            tint = Color(0xFF8B4F47)
                        )
                    }
                    IconButton(onClick = { /* Mark all as read */ }) {
                        Icon(
                            imageVector = Icons.Default.DoneAll,
                            contentDescription = "Mark all read",
                            tint = Color(0xFF8B4F47)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BlushPink.copy(alpha = 0.95f)
                )
            )
        }

        // Notifications List
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(PureBlack),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            itemsIndexed(notifications) { index, notification ->
                var isVisible by remember { mutableStateOf(false) }

                LaunchedEffect(Unit) {
                    delay(index * 80L)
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
                    NotificationCard(
                        notification = notification,
                        onClick = { /* Handle notification click */ }
                    )
                }
            }
        }
    }
}

@Composable
fun NotificationCard(
    notification: NotificationItem,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        color = notification.backgroundColor,
        shape = RoundedCornerShape(16.dp),
        shadowElevation = if (notification.isRead) 2.dp else 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Icon
            Surface(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                color = notification.iconBackground
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = notification.icon,
                        contentDescription = notification.title,
                        tint = notification.iconTint,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = notification.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = if (notification.isRead) FontWeight.Normal else FontWeight.Bold,
                            color = SoftCharcoal
                        )
                        if (!notification.isRead) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = CircleShape,
                                color = GentleLavender,
                                modifier = Modifier.size(8.dp)
                            ) {}
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = notification.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftCharcoal.copy(alpha = 0.8f),
                    fontWeight = if (notification.isRead) FontWeight.Normal else FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = SoftCharcoal.copy(alpha = 0.5f),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = notification.timestamp,
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftCharcoal.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}