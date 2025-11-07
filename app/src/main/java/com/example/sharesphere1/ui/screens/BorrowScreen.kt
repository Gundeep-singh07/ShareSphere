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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharesphere1.data.local.database.entities.Item
import com.example.sharesphere1.data.repository.MainRepository
import com.example.sharesphere1.ui.components.AppHeader
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BorrowScreen(
    userId: Int,
    mainRepository: MainRepository,
    onNavigate: (String) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = remember {
        listOf("All", "Tools", "Books", "Electronics", "Sports", "Kitchen", "Other")
    }

    // Get items from database
    val allItems by if (selectedCategory == "All") {
        mainRepository.getAvailableItems(userId).collectAsState(initial = emptyList())
    } else {
        mainRepository.getItemsByCategory(selectedCategory, userId).collectAsState(initial = emptyList())
    }

    // Filter by search query
    val filteredItems = remember(allItems, searchQuery) {
        if (searchQuery.isEmpty()) {
            allItems
        } else {
            allItems.filter {
                it.title.contains(searchQuery, ignoreCase = true) ||
                        it.description.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .statusBarsPadding()
    ) {
        AppHeader(
            title = "Borrow",
            subtitle = "Find what you need nearby",
            showNotifications = true
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                placeholder = {
                    Text("Search items...", color = WarmOffWhite.copy(alpha = 0.5f))
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Search",
                        tint = GentleLavender
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "Clear",
                                tint = WarmOffWhite.copy(alpha = 0.5f)
                            )
                        }
                    }
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = WarmOffWhite,
                    unfocusedTextColor = WarmOffWhite,
                    focusedBorderColor = GentleLavender,
                    unfocusedBorderColor = SoftCharcoal,
                    cursorColor = GentleLavender,
                    focusedContainerColor = SoftCharcoal.copy(alpha = 0.6f),
                    unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.4f)
                )
            )

            // Category Chips
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    CategoryChip(
                        text = category,
                        isSelected = selectedCategory == category,
                        onClick = { selectedCategory = category }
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
                            imageVector = Icons.Default.SearchOff,
                            contentDescription = null,
                            modifier = Modifier.size(80.dp),
                            tint = WarmOffWhite.copy(alpha = 0.3f)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "No items found",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite.copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Try adjusting your search or category",
                            fontSize = 14.sp,
                            color = WarmOffWhite.copy(alpha = 0.5f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredItems) { item ->
                        var isVisible by remember { mutableStateOf(false) }

                        LaunchedEffect(selectedCategory, searchQuery) {
                            delay(50L)
                            isVisible = true
                        }

                        AnimatedVisibility(
                            visible = isVisible,
                            enter = slideInHorizontally(
                                initialOffsetX = { it },
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                    stiffness = Spring.StiffnessMedium
                                )
                            ) + fadeIn()
                        ) {
                            BorrowItemCard(
                                item = item,
                                onClick = { /* Handle item click */ }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.05f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "chip_scale"
    )

    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = {
            Text(
                text = text,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                fontSize = 14.sp
            )
        },
        modifier = Modifier.graphicsLayer {
            scaleX = scale
            scaleY = scale
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = GentleLavender.copy(alpha = 0.3f),
            selectedLabelColor = WarmOffWhite,
            containerColor = SoftCharcoal,
            labelColor = WarmOffWhite.copy(alpha = 0.7f)
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = isSelected,
            selectedBorderColor = GentleLavender,
            borderColor = Color.Transparent,
            selectedBorderWidth = 2.dp
        )
    )
}

@Composable
fun BorrowItemCard(
    item: Item,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "card_scale"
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
            if (item.isAvailable) {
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
                        tint = categoryColor.copy(alpha = 0.9f),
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

                if (item.description.isNotEmpty()) {
                    Text(
                        text = item.description,
                        fontSize = 13.sp,
                        color = WarmOffWhite.copy(alpha = 0.6f),
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Category,
                        contentDescription = null,
                        tint = categoryColor,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = item.category,
                        fontSize = 12.sp,
                        color = WarmOffWhite.copy(alpha = 0.7f)
                    )
                }
            }

            // Status Badge
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (item.isAvailable)
                    SoftMintGreen.copy(alpha = 0.2f)
                else
                    BlushPink.copy(alpha = 0.2f),
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    text = if (item.isAvailable) "Available" else "In Use",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (item.isAvailable) SoftMintGreen else BlushPink,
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