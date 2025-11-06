package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharesphere1.ui.components.AppHeader
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay
import androidx.compose.foundation.background
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset

data class CommunityEvent(
    val icon: ImageVector,
    val title: String,
    val organizer: String,
    val date: String,
    val time: String,
    val attendees: Int,
    val description: String,
    val color: Color,
    val isJoined: Boolean = false
)

@Composable
fun CommunityScreen(
    onNavigate: (String) -> Unit = {}
) {
    val events = remember {
        listOf(
            CommunityEvent(
                Icons.Default.SelfImprovement,
                "Morning Yoga",
                "Lisa Johnson",
                "Sat, Nov 9",
                "9:00 AM",
                12,
                "Join us for a relaxing morning yoga session in Central Park",
                GentleLavender,
                isJoined = true
            ),
            CommunityEvent(
                Icons.Default.Restaurant,
                "Community BBQ",
                "Mike Roberts",
                "Sun, Nov 10",
                "2:00 PM",
                25,
                "Bring your favorite dish and meet your neighbors!",
                BlushPink
            ),
            CommunityEvent(
                Icons.Default.Recycling,
                "Neighborhood Cleanup",
                "Green Team",
                "Sat, Nov 16",
                "10:00 AM",
                18,
                "Help keep our community clean and beautiful",
                SoftMintGreen
            ),
            CommunityEvent(
                Icons.Default.LocalLibrary,
                "Book Club Meeting",
                "Sarah Miller",
                "Thu, Nov 14",
                "7:00 PM",
                8,
                "Discussing 'The Great Gatsby' this month",
                SkyBlue
            ),
            CommunityEvent(
                Icons.Default.Sports,
                "Basketball Tournament",
                "Sports Club",
                "Sun, Nov 17",
                "3:00 PM",
                32,
                "3v3 tournament, all skill levels welcome!",
                BlushPink
            )
        )
    }

    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Events", "Announcements")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        AppHeader(
            title = "Community",
            subtitle = "Stay connected with neighbors",
            showNotifications = true
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                modifier = Modifier.background(SoftCharcoal),
                containerColor = SoftCharcoal,
                contentColor = WarmOffWhite,
                indicator = { tabPositions ->
                    if (selectedTab < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = GentleLavender
                        )
                    }
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                fontWeight = if (selectedTab == index)
                                    FontWeight.Bold else FontWeight.Normal,
                                fontSize = 15.sp
                            )
                        },
                        selectedContentColor = GentleLavender,
                        unselectedContentColor = WarmOffWhite.copy(alpha = 0.6f)
                    )
                }
            }

            // Content
            when (selectedTab) {
                0 -> {
                    // Events List
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        itemsIndexed(events) { index, event ->
                            var isVisible by remember { mutableStateOf(false) }

                            LaunchedEffect(Unit) {
                                delay(index * 80L)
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
                                EventCard(
                                    event = event,
                                    onClick = { /* Handle event click */ }
                                )
                            }
                        }
                    }
                }
                1 -> {
                    // Announcements
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.Announcement,
                                contentDescription = null,
                                tint = GentleLavender.copy(alpha = 0.5f),
                                modifier = Modifier.size(64.dp)
                            )
                            Text(
                                "No announcements yet",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium,
                                color = WarmOffWhite.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
            }
        }
    }

    // FAB for creating event
    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        FloatingActionButton(
            onClick = { onNavigate("create_event") },
            containerColor = BlushPink,
            contentColor = SoftCharcoal,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 8.dp
            )
        ) {
            Icon(
                Icons.Default.Add,
                contentDescription = "Create Event",
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun EventCard(
    event: CommunityEvent,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    var isJoined by remember { mutableStateOf(event.isJoined) }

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
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = SoftCharcoal
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        onClick = {
            isPressed = true
            onClick()
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            // Header with gradient background
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(56.dp),
                    color = event.color.copy(alpha = 0.2f)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = event.icon,
                            contentDescription = event.title,
                            tint = event.color,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = event.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = WarmOffWhite
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = null,
                            tint = event.color.copy(alpha = 0.8f),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = event.organizer,
                            fontSize = 13.sp,
                            color = WarmOffWhite.copy(alpha = 0.7f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Description
            Text(
                text = event.description,
                fontSize = 14.sp,
                color = WarmOffWhite.copy(alpha = 0.8f),
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Date, Time, Attendees
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Date
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = SkyBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = event.date,
                            fontSize = 13.sp,
                            color = WarmOffWhite.copy(alpha = 0.9f),
                            fontWeight = FontWeight.Medium
                        )
                    }

                    // Time
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.AccessTime,
                            contentDescription = null,
                            tint = BlushPink,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = event.time,
                            fontSize = 13.sp,
                            color = WarmOffWhite.copy(alpha = 0.9f),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Attendees
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = SoftMintGreen.copy(alpha = 0.2f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Group,
                            contentDescription = null,
                            tint = SoftMintGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${event.attendees}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = SoftMintGreen
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Join Button
            Button(
                onClick = { isJoined = !isJoined },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isJoined)
                        event.color.copy(alpha = 0.3f)
                    else
                        event.color,
                    contentColor = if (isJoined)
                        WarmOffWhite
                    else
                        SoftCharcoal
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    if (isJoined) Icons.Default.Check else Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isJoined) "Joined" else "Join Event",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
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