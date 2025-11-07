package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Announcement
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharesphere1.data.repository.MainRepository
import com.example.sharesphere1.ui.screens.dialogs.*
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

data class CreateOption(
    val icon: ImageVector,
    val title: String,
    val description: String,
    val gradient: List<Color>,
    val route: String
)

@Composable
fun CreateScreen(
    userId: Int,
    mainRepository: MainRepository,
    onNavigate: (String) -> Unit = {}
) {
    var showDialog by remember { mutableStateOf<String?>(null) }

    val createOptions = remember {
        listOf(
            CreateOption(
                Icons.Default.Handshake,
                "Lend an Item",
                "Share what you have with neighbors",
                listOf(SoftMintGreen.copy(alpha = 0.3f), SoftMintGreen.copy(alpha = 0.1f)),
                "lend_item"
            ),
            CreateOption(
                Icons.Default.ShoppingCart,
                "Request to Borrow",
                "Find what you need nearby",
                listOf(SkyBlue.copy(alpha = 0.3f), SkyBlue.copy(alpha = 0.1f)),
                "borrow_request"
            ),
            CreateOption(
                Icons.Default.Event,
                "Create Event",
                "Organize a community gathering",
                listOf(BlushPink.copy(alpha = 0.3f), BlushPink.copy(alpha = 0.1f)),
                "create_event"
            ),
            CreateOption(
                Icons.AutoMirrored.Filled.Announcement,
                "Post Announcement",
                "Share news with your community",
                listOf(GentleLavender.copy(alpha = 0.3f), GentleLavender.copy(alpha = 0.1f)),
                "announcement"
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Header with gradient
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.Transparent
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    GentleLavender.copy(alpha = 0.4f),
                                    PureBlack
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = GentleLavender
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Create Something New",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Choose what you'd like to share",
                            fontSize = 14.sp,
                            color = WarmOffWhite.copy(alpha = 0.7f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Options
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                createOptions.forEachIndexed { index, option ->
                    var isVisible by remember { mutableStateOf(false) }

                    LaunchedEffect(Unit) {
                        delay(index * 100L)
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
                        ImprovedCreateOptionCard(
                            option = option,
                            onClick = { showDialog = option.route }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(60.dp))
            }
        }
    }

    // Show dialogs based on selection
    when (showDialog) {
        "lend_item" -> {
            CreateItemDialog(
                userId = userId,
                onDismiss = { showDialog = null },
                onCreateItem = { item ->
                    mainRepository.createItem(item)
                }
            )
        }
        "borrow_request" -> {
            CreateBorrowRequestDialog(
                userId = userId,
                onDismiss = { showDialog = null },
                onCreateRequest = { request ->
                    mainRepository.createBorrowRequest(request)
                }
            )
        }
        "create_event" -> {
            CreateEventDialog(
                userId = userId,
                onDismiss = { showDialog = null },
                onCreateEvent = { event ->
                    mainRepository.createEvent(event)
                }
            )
        }
        "announcement" -> {
            CreateAnnouncementDialog(
                userId = userId,
                onDismiss = { showDialog = null },
                onCreateAnnouncement = { announcement ->
                    mainRepository.createAnnouncement(announcement)
                }
            )
        }
    }
}

@Composable
fun ImprovedCreateOptionCard(
    option: CreateOption,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "scale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        ),
        onClick = {
            isPressed = true
            onClick()
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = option.gradient
                    )
                )
                .clip(RoundedCornerShape(24.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon with glow effect
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    option.gradient[0].copy(alpha = 0.6f),
                                    option.gradient[0].copy(alpha = 0.2f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = option.icon,
                        contentDescription = option.title,
                        tint = when (option.route) {
                            "lend_item" -> SoftMintGreen
                            "borrow_request" -> SkyBlue
                            "create_event" -> BlushPink
                            else -> GentleLavender
                        },
                        modifier = Modifier.size(40.dp)
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                // Text Content
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = option.title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = WarmOffWhite
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = option.description,
                        fontSize = 14.sp,
                        color = WarmOffWhite.copy(alpha = 0.7f),
                        lineHeight = 20.sp
                    )
                }

                // Arrow with animation
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = null,
                    tint = WarmOffWhite.copy(alpha = 0.5f),
                    modifier = Modifier.size(28.dp)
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