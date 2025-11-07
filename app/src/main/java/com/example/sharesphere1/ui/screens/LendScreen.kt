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
import com.example.sharesphere1.data.local.database.entities.Item
import com.example.sharesphere1.data.repository.MainRepository
import com.example.sharesphere1.ui.components.AppHeader
import com.example.sharesphere1.ui.screens.dialogs.CreateItemDialog
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun LendScreen(
    userId: Int,
    mainRepository: MainRepository,
    onNavigate: (String) -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Available", "Lent")
    var showAddDialog by remember { mutableStateOf(false) }

    // Get user's items from database
    val allUserItems by mainRepository.getUserItems(userId).collectAsState(initial = emptyList())

    // Filter items
    val filteredItems = remember(allUserItems, selectedFilter) {
        when (selectedFilter) {
            "Available" -> allUserItems.filter { it.isAvailable }
            "Lent" -> allUserItems.filter { !it.isAvailable }
            else -> allUserItems
        }
    }

    // Calculate stats
    val totalItems = allUserItems.size
    val lentItems = allUserItems.count { !it.isAvailable }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PureBlack)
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
                        value = lentItems.toString(),
                        label = "Currently Lent",
                        color = SoftMintGreen,
                        modifier = Modifier.weight(1f)
                    )
                    StatsCard(
                        value = totalItems.toString(),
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
                    items(filters) { filter ->
                        FilterChip(
                            selected = selectedFilter == filter,
                            onClick = { selectedFilter = filter },
                            label = {
                                Text(
                                    filter,
                                    fontWeight = if (selectedFilter == filter)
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
                                selected = selectedFilter == filter,
                                selectedBorderColor = SoftMintGreen,
                                borderColor = Color.Transparent,
                                selectedBorderWidth = 2.dp
                            )
                        )
                    }
                }

                // Items List
                if (filteredItems.isEmpty()) {
                    // Empty State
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
                                imageVector = Icons.Default.Inventory,
                                contentDescription = null,
                                modifier = Modifier.size(80.dp),
                                tint = WarmOffWhite.copy(alpha = 0.3f)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = if (allUserItems.isEmpty()) {
                                    "No items yet"
                                } else {
                                    "No ${selectedFilter.lowercase()} items"
                                },
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = WarmOffWhite.copy(alpha = 0.7f)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (allUserItems.isEmpty()) {
                                    "Tap + to add your first item"
                                } else {
                                    "Try selecting a different filter"
                                },
                                fontSize = 14.sp,
                                color = WarmOffWhite.copy(alpha = 0.5f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 100.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(filteredItems) { item ->
                            var isVisible by remember { mutableStateOf(false) }

                            LaunchedEffect(selectedFilter) {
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
                                LendingItemCard(
                                    item = item,
                                    onClick = { /* Handle item click */ }
                                )
                            }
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
                onClick = { showAddDialog = true },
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

    // Show Add Item Dialog
    if (showAddDialog) {
        CreateItemDialog(
            userId = userId,
            onDismiss = { showAddDialog = false },
            onCreateItem = { item ->
                mainRepository.createItem(item)
            }
        )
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
    item: Item,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )

    val categoryColor = when (item.category) {
        "Tools" -> SkyBlue
        "Books" -> SoftMintGreen
        "Electronics" -> GentleLavender
        "Sports" -> BlushPink
        "Kitchen" -> PeachBg
        else -> WarmOffWhite
    }

    val categoryIcon = when (item.category) {
        "Tools" -> Icons.Default.Build
        "Books" -> Icons.Default.MenuBook
        "Electronics" -> Icons.Default.Laptop
        "Sports" -> Icons.Default.SportsBasketball
        "Kitchen" -> Icons.Default.Blender
        else -> Icons.Default.Category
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
                color = categoryColor.copy(alpha = 0.2f),
                modifier = Modifier.size(64.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = categoryIcon,
                        contentDescription = item.title,
                        tint = categoryColor,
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

                if (!item.isAvailable && item.dueDate != null) {
                    Text(
                        text = "Due: ${item.dueDate}",
                        fontSize = 12.sp,
                        color = BlushPink,
                        fontWeight = FontWeight.Medium
                    )
                } else if (item.isAvailable) {
                    Text(
                        text = "Ready to lend",
                        fontSize = 13.sp,
                        color = WarmOffWhite.copy(alpha = 0.6f)
                    )
                }
            }

            // Status Badge
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (item.isAvailable) {
                    SkyBlue.copy(alpha = 0.2f)
                } else {
                    SoftMintGreen.copy(alpha = 0.2f)
                }
            ) {
                Text(
                    text = if (item.isAvailable) "Available" else "Lent",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (item.isAvailable) SkyBlue else SoftMintGreen,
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