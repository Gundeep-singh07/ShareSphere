package com.example.sharesphere1.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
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

data class LendingItem(
    val icon: ImageVector,
    val title: String,
    val borrower: String?,
    val dueDate: String?,
    val status: LendStatus,
    val color: Color
)

enum class LendStatus {
    AVAILABLE,
    LENT,
    REQUESTED
}

@Composable
fun LendScreen(
    onNavigate: (String) -> Unit = {}
) {
    val lendingItems = remember {
        listOf(
            LendingItem(
                Icons.Default.MenuBook,
                "The Little Prince",
                "Sarah M.",
                "Nov 12",
                LendStatus.LENT,
                SoftMintGreen
            ),
            LendingItem(
                Icons.Default.Build,
                "Cordless Drill",
                null,
                null,
                LendStatus.AVAILABLE,
                SkyBlue
            ),
            LendingItem(
                Icons.Default.Blender,
                "Food Processor",
                "Emma W.",
                null,
                LendStatus.REQUESTED,
                GentleLavender
            ),
            LendingItem(
                Icons.Default.SportsSoccer,
                "Soccer Ball",
                null,
                null,
                LendStatus.AVAILABLE,
                BlushPink
            ),
            LendingItem(
                Icons.Default.Laptop,
                "iPad Pro",
                "Mike R.",
                "Nov 15",
                LendStatus.LENT,
                SkyBlue
            )
        )
    }

    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Available", "Lent", "Requested")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        AppHeader(
            title = "My Lending",
            subtitle = "Items you're sharing",
            showNotifications = true
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Stats Cards
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatsCard(
                    value = "2",
                    label = "Currently Lent",
                    color = SoftMintGreen,
                    modifier = Modifier.weight(1f)
                )
                StatsCard(
                    value = "5",
                    label = "Total Items",
                    color = GentleLavender,
                    modifier = Modifier.weight(1f)
                )
            }

            // Filter Chips
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filters.size) { index ->
                    FilterChip(
                        selected = selectedFilter == filters[index],
                        onClick = { selectedFilter = filters[index] },
                        label = {
                            Text(
                                filters[index],
                                fontWeight = if (selectedFilter == filters[index])
                                    FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SoftMintGreen.copy(alpha = 0.3f),
                            selectedLabelColor = WarmOffWhite,
                            containerColor = SoftCharcoal,
                            labelColor = WarmOffWhite.copy(alpha = 0.7f)
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedFilter == filters[index],
                            selectedBorderColor = SoftMintGreen,
                            borderColor = Color.Transparent,
                            selectedBorderWidth = 2.dp
                        )
                    )
                }
            }

            // Items List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val filteredItems = lendingItems.filter { item ->
                    when (selectedFilter) {
                        "Available" -> item.status == LendStatus.AVAILABLE
                        "Lent" -> item.status == LendStatus.LENT
                        "Requested" -> item.status == LendStatus.REQUESTED
                        else -> true
                    }
                }

                itemsIndexed(filteredItems) { index, item ->
                    var isVisible by remember { mutableStateOf(false) }

                    LaunchedEffect(selectedFilter) {
                        delay(index * 60L)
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
                        LendingItemCard(
                            item = item,
                            onClick = { /* Handle item click */ }
                        )
                    }
                }
            }
        }
    }

    // FAB for adding new item
    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        FloatingActionButton(
            onClick = { onNavigate("create_lend") },
            containerColor = SoftMintGreen,
            contentColor = SoftCharcoal,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 8.dp
            )
        ) {
            Icon(
                Icons.Default.Add,
                contentDescription = "Add Item",
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun StatsCard(
    value: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isVisible = true
    }

    AnimatedVisibility(
        visible = isVisible,
        enter = scaleIn(
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            )
        ) + fadeIn()
    ) {
        Card(
            modifier = modifier.height(90.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = color.copy(alpha = 0.15f)
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = value,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
                Text(
                    text = label,
                    fontSize = 12.sp,
                    color = WarmOffWhite.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun LendingItemCard(
    item: LendingItem,
    onClick: () -> Unit
) {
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
            onClick()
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
                shape = RoundedCornerShape(14.dp),
                color = item.color.copy(alpha = 0.2f),
                modifier = Modifier.size(64.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = item.color,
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
                    text = item.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = WarmOffWhite
                )
                Spacer(modifier = Modifier.height(4.dp))

                when (item.status) {
                    LendStatus.LENT -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null,
                                tint = SoftMintGreen,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Borrowed by ${item.borrower}",
                                fontSize = 13.sp,
                                color = WarmOffWhite.copy(alpha = 0.7f)
                            )
                        }
                        item.dueDate?.let {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Due: $it",
                                fontSize = 12.sp,
                                color = BlushPink,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    LendStatus.REQUESTED -> {
                        Text(
                            text = "Request from ${item.borrower}",
                            fontSize = 13.sp,
                            color = GentleLavender,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    LendStatus.AVAILABLE -> {
                        Text(
                            text = "Ready to lend",
                            fontSize = 13.sp,
                            color = WarmOffWhite.copy(alpha = 0.6f)
                        )
                    }
                }
            }

            // Status Badge
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = when (item.status) {
                    LendStatus.AVAILABLE -> SkyBlue.copy(alpha = 0.2f)
                    LendStatus.LENT -> SoftMintGreen.copy(alpha = 0.2f)
                    LendStatus.REQUESTED -> GentleLavender.copy(alpha = 0.2f)
                }
            ) {
                Text(
                    text = when (item.status) {
                        LendStatus.AVAILABLE -> "Available"
                        LendStatus.LENT -> "Lent"
                        LendStatus.REQUESTED -> "Pending"
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = when (item.status) {
                        LendStatus.AVAILABLE -> SkyBlue
                        LendStatus.LENT -> SoftMintGreen
                        LendStatus.REQUESTED -> GentleLavender
                    },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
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