package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Announcement
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharesphere1.data.local.database.entities.Announcement
import com.example.sharesphere1.data.local.database.entities.Event
import com.example.sharesphere1.data.repository.MainRepository
import com.example.sharesphere1.ui.components.AppHeader
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun CommunityScreen(
    mainRepository: MainRepository,
    onNavigate: (String) -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("Events") }
    val tabs = listOf("Events", "Announcements")

    // Get data from database
    val events by mainRepository.getAllEvents().collectAsState(initial = emptyList())
    val announcements by mainRepository.getAllAnnouncements().collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .statusBarsPadding()
    ) {
        AppHeader(
            title = "Community",
            subtitle = "Connect with neighbors",
            showNotifications = true
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Tab Row
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(tabs) { tab ->
                    val isSelected = selectedTab == tab
                    val scale by animateFloatAsState(
                        targetValue = if (isSelected) 1.05f else 1f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "tab_scale"
                    )

                    Surface(
                        onClick = { selectedTab = tab },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) BlushPink.copy(alpha = 0.3f) else SoftCharcoal,
                        modifier = Modifier.graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (tab == "Events") Icons.Default.Event else Icons.AutoMirrored.Filled.Announcement,
                                contentDescription = null,
                                tint = if (isSelected) BlushPink else WarmOffWhite.copy(alpha = 0.6f),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = tab,
                                fontSize = 15.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) WarmOffWhite else WarmOffWhite.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }

            // Content
            Crossfade(
                targetState = selectedTab,
                animationSpec = tween(300),
                label = "tab_content"
            ) { tab ->
                when (tab) {
                    "Events" -> {
                        if (events.isEmpty()) {
                            EmptyState(
                                icon = Icons.Default.Event,
                                title = "No events yet",
                                subtitle = "Create an event to get started"
                            )
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(events) { event ->
                                    var isVisible by remember { mutableStateOf(false) }

                                    LaunchedEffect(Unit) {
                                        delay(50L)
                                        isVisible = true
                                    }

                                    AnimatedVisibility(
                                        visible = isVisible,
                                        enter = slideInVertically(
                                            initialOffsetY = { it / 2 },
                                            animationSpec = spring(
                                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                                stiffness = Spring.StiffnessMedium
                                            )
                                        ) + fadeIn()
                                    ) {
                                        EventCard(event = event)
                                    }
                                }
                            }
                        }
                    }
                    "Announcements" -> {
                        if (announcements.isEmpty()) {
                            EmptyState(
                                icon = Icons.AutoMirrored.Filled.Announcement,
                                title = "No announcements yet",
                                subtitle = "Post an announcement to share news"
                            )
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(announcements) { announcement ->
                                    var isVisible by remember { mutableStateOf(false) }

                                    LaunchedEffect(Unit) {
                                        delay(50L)
                                        isVisible = true
                                    }

                                    AnimatedVisibility(
                                        visible = isVisible,
                                        enter = slideInVertically(
                                            initialOffsetY = { it / 2 },
                                            animationSpec = spring(
                                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                                stiffness = Spring.StiffnessMedium
                                            )
                                        ) + fadeIn()
                                    ) {
                                        AnnouncementCard(announcement = announcement)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyState(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = WarmOffWhite.copy(alpha = 0.3f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = WarmOffWhite.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = WarmOffWhite.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun EventCard(event: Event) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = SoftCharcoal
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        onClick = {
            isPressed = true
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Icon
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = BlushPink.copy(alpha = 0.2f),
                modifier = Modifier.size(64.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = Icons.Default.Event,
                        contentDescription = null,
                        tint = BlushPink,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Content
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = event.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = WarmOffWhite
                )
                Spacer(modifier = Modifier.height(6.dp))

                if (event.description.isNotEmpty()) {
                    Text(
                        text = event.description,
                        fontSize = 14.sp,
                        color = WarmOffWhite.copy(alpha = 0.7f),
                        maxLines = 2
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = SoftMintGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = event.location,
                        fontSize = 13.sp,
                        color = WarmOffWhite.copy(alpha = 0.8f)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = SkyBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${event.date} at ${event.time}",
                        fontSize = 13.sp,
                        color = WarmOffWhite.copy(alpha = 0.8f)
                    )
                }

                if (event.attendeesCount > 0) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.People,
                            contentDescription = null,
                            tint = GentleLavender,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${event.attendeesCount} attending",
                            fontSize = 13.sp,
                            color = WarmOffWhite.copy(alpha = 0.8f)
                        )
                    }
                }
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

@Composable
fun AnnouncementCard(announcement: Announcement) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )

    val categoryColor = when (announcement.category) {
        "Urgent" -> BlushPink
        "Info" -> SkyBlue
        "Warning" -> Color(0xFFFFB74D)
        else -> GentleLavender
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = SoftCharcoal
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        onClick = {
            isPressed = true
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = categoryColor.copy(alpha = 0.2f)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Announcement,
                            contentDescription = null,
                            tint = categoryColor,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = announcement.title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = announcement.category,
                            fontSize = 12.sp,
                            color = categoryColor,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Priority Badge
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = when (announcement.priority) {
                        "High" -> BlushPink.copy(alpha = 0.2f)
                        "Medium" -> SkyBlue.copy(alpha = 0.2f)
                        else -> SoftMintGreen.copy(alpha = 0.2f)
                    }
                ) {
                    Text(
                        text = announcement.priority,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = when (announcement.priority) {
                            "High" -> BlushPink
                            "Medium" -> SkyBlue
                            else -> SoftMintGreen
                        },
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = announcement.message,
                fontSize = 14.sp,
                color = WarmOffWhite.copy(alpha = 0.8f),
                lineHeight = 20.sp
            )
        }
    }

    LaunchedEffect(isPressed) {
        if (isPressed) {
            delay(100)
            isPressed = false
        }
    }
}