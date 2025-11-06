package com.example.sharesphere1.ui.components
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sharesphere1.ui.theme.*

data class NavItem(
    val route: String,
    val icon: ImageVector,
    val label: String,
    val isSpecial: Boolean = false
)

@Composable
fun BottomNavigationBar(
    selectedRoute: String,
    onNavigate: (String) -> Unit
) {
    val navItems = remember {
        listOf(
            NavItem("home", Icons.Default.Home, "Home"),
            NavItem("borrow", Icons.Default.ShoppingCart, "Borrow"),
            NavItem("create", Icons.Default.Add, "Create", isSpecial = true),
            NavItem("lend", Icons.Default.Handshake, "Lend"),
            NavItem("community", Icons.Default.Groups, "Community"),
            NavItem("messages", Icons.Default.Message, "Messages"),
            NavItem("notifications", Icons.Default.Notifications, "Alerts"),
            NavItem("profile", Icons.Default.Person, "Profile"),
            NavItem("settings", Icons.Default.Settings, "Settings")
        )
    }

    val scrollState = rememberScrollState()

    Surface(
        color = DeepCharcoal,
        tonalElevation = 12.dp,
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
        ) {
            // Scrollable Navigation Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .height(65.dp)
                    .horizontalScroll(scrollState)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                navItems.forEach { item ->
                    val isSelected = selectedRoute == item.route
                    val scale by animateFloatAsState(
                        targetValue = if (isSelected && !item.isSpecial) 1.05f else 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "scale_${item.route}"
                    )

                    if (item.isSpecial) {
                        // Special Create Button
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier.width(80.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.padding(vertical = 4.dp)
                            ) {
                                FloatingActionButton(
                                    onClick = { onNavigate(item.route) },
                                    modifier = Modifier.size(48.dp),
                                    containerColor = GentleLavender,
                                    contentColor = Color.White,
                                    elevation = FloatingActionButtonDefaults.elevation(
                                        defaultElevation = 8.dp,
                                        pressedElevation = 12.dp
                                    ),
                                    shape = CircleShape
                                ) {
                                    Icon(
                                        Icons.Default.Add,
                                        contentDescription = "Create",
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.label,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                    maxLines = 1,
                                    color = if (isSelected) GentleLavender else WarmOffWhite.copy(alpha = 0.5f)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    } else {
                        // Regular Navigation Items
                        Surface(
                            onClick = { onNavigate(item.route) },
                            modifier = Modifier.width(75.dp),
                            color = if (isSelected) {
                                when (item.route) {
                                    "home" -> GentleLavender.copy(alpha = 0.15f)
                                    "borrow" -> SkyBlue.copy(alpha = 0.15f)
                                    "lend" -> SoftMintGreen.copy(alpha = 0.15f)
                                    "community" -> BlushPink.copy(alpha = 0.15f)
                                    "messages" -> LightViolet.copy(alpha = 0.15f)
                                    "notifications" -> BlushPink.copy(alpha = 0.15f)
                                    "profile" -> SoftMintGreen.copy(alpha = 0.15f)
                                    "settings" -> WarmOffWhite.copy(alpha = 0.15f)
                                    else -> GentleLavender.copy(alpha = 0.15f)
                                }
                            } else Color.Transparent,
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .padding(vertical = 8.dp, horizontal = 4.dp)
                            ) {
                                Icon(
                                    item.icon,
                                    contentDescription = item.label,
                                    modifier = Modifier
                                        .size(22.dp)
                                        .scale(scale),
                                    tint = if (isSelected) {
                                        when (item.route) {
                                            "home" -> GentleLavender
                                            "borrow" -> SkyBlue
                                            "lend" -> SoftMintGreen
                                            "community" -> BlushPink
                                            "messages" -> LightViolet
                                            "notifications" -> BlushPink
                                            "profile" -> SoftMintGreen
                                            "settings" -> WarmOffWhite
                                            else -> GentleLavender
                                        }
                                    } else WarmOffWhite.copy(alpha = 0.5f)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.label,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                    maxLines = 1,
                                    color = if (isSelected) {
                                        when (item.route) {
                                            "home" -> GentleLavender
                                            "borrow" -> SkyBlue
                                            "lend" -> SoftMintGreen
                                            "community" -> BlushPink
                                            "messages" -> LightViolet
                                            "notifications" -> BlushPink
                                            "profile" -> SoftMintGreen
                                            "settings" -> WarmOffWhite
                                            else -> GentleLavender
                                        }
                                    } else WarmOffWhite.copy(alpha = 0.5f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}