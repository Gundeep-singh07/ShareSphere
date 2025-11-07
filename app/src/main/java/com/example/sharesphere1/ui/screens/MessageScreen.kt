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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

data class MessageItem(
    val userAvatar: String,
    val userName: String,
    val lastMessage: String,
    val timestamp: String,
    val unreadCount: Int = 0,
    val backgroundColor: Color,
    val isOnline: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesScreen(
    onNavigate: (String) -> Unit = {}
) {
    val messages = remember {
        listOf(
            MessageItem(
                userAvatar = "👩",
                userName = "Alex S.",
                lastMessage = "The book is available tomorrow!",
                timestamp = "2m ago",
                unreadCount = 2,
                backgroundColor = MintBg.copy(alpha = 0.95f),
                isOnline = true
            ),
            MessageItem(
                userAvatar = "👨",
                userName = "Ben R.",
                lastMessage = "Thanks for lending the mixer!",
                timestamp = "1h ago",
                unreadCount = 0,
                backgroundColor = PeachBg.copy(alpha = 0.95f),
                isOnline = true
            ),
            MessageItem(
                userAvatar = "👩",
                userName = "Lisa M.",
                lastMessage = "See you at yoga class tomorrow",
                timestamp = "3h ago",
                unreadCount = 1,
                backgroundColor = LightBlueBg.copy(alpha = 0.95f),
                isOnline = false
            ),
            MessageItem(
                userAvatar = "👦",
                userName = "Tom H.",
                lastMessage = "Is the drill still available?",
                timestamp = "5h ago",
                unreadCount = 0,
                backgroundColor = LightLavenderBg.copy(alpha = 0.95f),
                isOnline = false
            ),
            MessageItem(
                userAvatar = "🎉",
                userName = "Community Group",
                lastMessage = "Block party details updated",
                timestamp = "1d ago",
                unreadCount = 3,
                backgroundColor = PeachBg.copy(alpha = 0.9f),
                isOnline = false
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
            color = LightViolet.copy(alpha = 0.95f),
            shadowElevation = 8.dp
        ) {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Messages",
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftCharcoal
                        )
                        Text(
                            text = "${messages.count { it.unreadCount > 0 }} unread conversations",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftCharcoal.copy(alpha = 0.6f)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Search messages */ }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Color(0xFF6B5B95)
                        )
                    }
                    IconButton(onClick = { /* New message */ }) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "New Message",
                            tint = Color(0xFF6B5B95)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = LightViolet.copy(alpha = 0.95f)
                )
            )
        }

        // Messages List
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(PureBlack),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            itemsIndexed(messages) { index, message ->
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
                    MessageCard(
                        message = message,
                        onClick = { /* Navigate to chat */ }
                    )
                }
            }
        }
    }
}

@Composable
fun MessageCard(
    message: MessageItem,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        color = message.backgroundColor,
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar with online indicator
            Box {
                Surface(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape),
                    color = WarmOffWhite.copy(alpha = 0.3f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = message.userAvatar,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }

                if (message.isOnline) {
                    Surface(
                        modifier = Modifier
                            .size(14.dp)
                            .align(Alignment.BottomEnd),
                        color = SoftMintGreen,
                        shape = CircleShape
                    ) {}
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Message content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = message.userName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (message.unreadCount > 0) FontWeight.Bold else FontWeight.SemiBold,
                        color = SoftCharcoal
                    )
                    Text(
                        text = message.timestamp,
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftCharcoal.copy(alpha = 0.6f)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = message.lastMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftCharcoal.copy(alpha = 0.8f),
                        fontWeight = if (message.unreadCount > 0) FontWeight.Medium else FontWeight.Normal,
                        maxLines = 1,
                        modifier = Modifier.weight(1f)
                    )

                    if (message.unreadCount > 0) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = CircleShape,
                            color = GentleLavender,
                            modifier = Modifier.size(24.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = message.unreadCount.toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = WarmOffWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}