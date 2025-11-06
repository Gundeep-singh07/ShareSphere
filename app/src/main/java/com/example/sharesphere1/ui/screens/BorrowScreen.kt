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

data class BorrowItem(
    val icon: ImageVector,
    val title: String,
    val owner: String,
    val distance: String,
    val category: String,
    val color: Color,
    val available: Boolean = true
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BorrowScreen(
    onNavigate: (String) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = remember {
        listOf("All", "Tools", "Books", "Electronics", "Sports", "Kitchen")
    }

    val borrowItems = remember {
        listOf(
            BorrowItem(
                Icons.Default.Build,
                "Power Drill",
                "John D.",
                "0.5 km",
                "Tools",
                SkyBlue
            ),
            BorrowItem(
                Icons.Default.MenuBook,
                "The Great Gatsby",
                "Sarah M.",
                "1.2 km",
                "Books",
                SoftMintGreen
            ),
            BorrowItem(
                Icons.Default.Camera,
                "DSLR Camera",
                "Mike R.",
                "0.8 km",
                "Electronics",
                GentleLavender
            ),
            BorrowItem(
                Icons.Default.SportsBasketball,
                "Basketball",
                "Tom H.",
                "1.5 km",
                "Sports",
                BlushPink
            ),
            BorrowItem(
                Icons.Default.Blender,
                "Stand Mixer",
                "Emma W.",
                "0.3 km",
                "Kitchen",
                PeachBg,
                available = false
            ),
            BorrowItem(
                Icons.Default.Handyman,
                "Ladder",
                "Chris P.",
                "2.1 km",
                "Tools",
                SkyBlue
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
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
                items(categories.size) { index ->
                    val category = categories[index]
                    CategoryChip(
                        text = category,
                        isSelected = selectedCategory == category,
                        onClick = { selectedCategory = category }
                    )
                }
            }

            // Items List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val filteredItems = borrowItems.filter {
                    (selectedCategory == "All" || it.category == selectedCategory) &&
                            (searchQuery.isEmpty() || it.title.contains(searchQuery, ignoreCase = true))
                }

                itemsIndexed(filteredItems) { index, item ->
                    var isVisible by remember { mutableStateOf(false) }

                    LaunchedEffect(selectedCategory, searchQuery) {
                        delay(index * 50L)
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
    item: BorrowItem,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "card_scale"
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
            if (item.available) {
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
                        tint = item.color.copy(alpha = 0.9f),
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
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = GentleLavender,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = item.owner,
                        fontSize = 13.sp,
                        color = WarmOffWhite.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = BlushPink,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = item.distance,
                        fontSize = 13.sp,
                        color = WarmOffWhite.copy(alpha = 0.7f)
                    )
                }
            }

            // Status Badge
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = if (item.available)
                    SoftMintGreen.copy(alpha = 0.2f)
                else
                    BlushPink.copy(alpha = 0.2f),
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    text = if (item.available) "Available" else "In Use",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (item.available) SoftMintGreen else BlushPink,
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