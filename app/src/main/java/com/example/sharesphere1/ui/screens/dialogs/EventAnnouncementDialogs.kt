package com.example.sharesphere1.ui.screens.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.sharesphere1.data.local.database.entities.Announcement
import com.example.sharesphere1.data.local.database.entities.Event
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.launch

// ========== CREATE EVENT DIALOG ==========
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEventDialog(
    userId: Int,
    onDismiss: () -> Unit,
    onCreateEvent: suspend (Event) -> Result<Long>
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Dialog(
        onDismissRequest = { if (!isLoading) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.88f),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = DeepCharcoal
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Create Event",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite
                        )
                        Text(
                            text = "Organize a gathering",
                            fontSize = 14.sp,
                            color = WarmOffWhite.copy(alpha = 0.6f)
                        )
                    }
                    IconButton(onClick = { if (!isLoading) onDismiss() }) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = "Close",
                            tint = WarmOffWhite
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Error message
                if (errorMessage.isNotEmpty()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = BlushPink.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Error,
                                contentDescription = null,
                                tint = BlushPink,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = errorMessage,
                                color = WarmOffWhite,
                                fontSize = 13.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Title Field
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Event Name") },
                    placeholder = { Text("e.g., Community BBQ, Yoga Class") },
                    leadingIcon = {
                        Icon(Icons.Default.Event, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BlushPink,
                        focusedLabelColor = BlushPink,
                        focusedLeadingIconColor = BlushPink,
                        unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                        unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                        unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                        focusedTextColor = WarmOffWhite,
                        unfocusedTextColor = WarmOffWhite,
                        cursorColor = BlushPink,
                        focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                        unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Location Field
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text("Location") },
                    placeholder = { Text("e.g., Community Park, 123 Main St") },
                    leadingIcon = {
                        Icon(Icons.Default.LocationOn, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SoftMintGreen,
                        focusedLabelColor = SoftMintGreen,
                        focusedLeadingIconColor = SoftMintGreen,
                        unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                        unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                        unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                        focusedTextColor = WarmOffWhite,
                        unfocusedTextColor = WarmOffWhite,
                        cursorColor = SoftMintGreen,
                        focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                        unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Date and Time Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Date Field
                    OutlinedTextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text("Date") },
                        placeholder = { Text("Nov 15") },
                        leadingIcon = {
                            Icon(Icons.Default.CalendarToday, contentDescription = null)
                        },
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SkyBlue,
                            focusedLabelColor = SkyBlue,
                            focusedLeadingIconColor = SkyBlue,
                            unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                            unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                            unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                            focusedTextColor = WarmOffWhite,
                            unfocusedTextColor = WarmOffWhite,
                            cursorColor = SkyBlue,
                            focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                            unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true
                    )

                    // Time Field
                    OutlinedTextField(
                        value = time,
                        onValueChange = { time = it },
                        label = { Text("Time") },
                        placeholder = { Text("2:00 PM") },
                        leadingIcon = {
                            Icon(Icons.Default.AccessTime, contentDescription = null)
                        },
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GentleLavender,
                            focusedLabelColor = GentleLavender,
                            focusedLeadingIconColor = GentleLavender,
                            unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                            unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                            unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                            focusedTextColor = WarmOffWhite,
                            unfocusedTextColor = WarmOffWhite,
                            cursorColor = GentleLavender,
                            focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                            unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Description Field
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    placeholder = { Text("What's this event about?") },
                    leadingIcon = {
                        Icon(Icons.Default.Description, contentDescription = null)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BlushPink,
                        focusedLabelColor = BlushPink,
                        focusedLeadingIconColor = BlushPink,
                        unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                        unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                        unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                        focusedTextColor = WarmOffWhite,
                        unfocusedTextColor = WarmOffWhite,
                        cursorColor = BlushPink,
                        focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                        unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    maxLines = 5
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Create Button
                Button(
                    onClick = {
                        if (title.isBlank()) {
                            errorMessage = "Please enter an event name"
                            return@Button
                        }
                        if (location.isBlank()) {
                            errorMessage = "Please enter a location"
                            return@Button
                        }
                        if (date.isBlank()) {
                            errorMessage = "Please enter a date"
                            return@Button
                        }
                        if (time.isBlank()) {
                            errorMessage = "Please enter a time"
                            return@Button
                        }

                        isLoading = true
                        errorMessage = ""

                        scope.launch {
                            val event = Event(
                                userId = userId,
                                title = title.trim(),
                                description = description.trim(),
                                location = location.trim(),
                                date = date.trim(),
                                time = time.trim(),
                                attendeesCount = 0
                            )

                            val result = onCreateEvent(event)
                            isLoading = false

                            if (result.isSuccess) {
                                onDismiss()
                            } else {
                                errorMessage = result.exceptionOrNull()?.message
                                    ?: "Failed to create event"
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BlushPink,
                        contentColor = SoftCharcoal,
                        disabledContainerColor = BlushPink.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = SoftCharcoal,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            Icons.Default.Event,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Create Event",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Cancel Button
                OutlinedButton(
                    onClick = { if (!isLoading) onDismiss() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !isLoading,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = WarmOffWhite
                    ),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    Text(
                        "Cancel",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

// ========== CREATE ANNOUNCEMENT DIALOG ==========
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateAnnouncementDialog(
    userId: Int,
    onDismiss: () -> Unit,
    onCreateAnnouncement: suspend (Announcement) -> Result<Long>
) {
    var title by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("General") }
    var selectedPriority by remember { mutableStateOf("Medium") }
    var categoryExpanded by remember { mutableStateOf(false) }
    var priorityExpanded by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val categories = listOf("General", "Urgent", "Info", "Warning")
    val priorities = listOf("Low", "Medium", "High")
    val scope = rememberCoroutineScope()

    Dialog(
        onDismissRequest = { if (!isLoading) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.88f),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = DeepCharcoal
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Post Announcement",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite
                        )
                        Text(
                            text = "Share with community",
                            fontSize = 14.sp,
                            color = WarmOffWhite.copy(alpha = 0.6f)
                        )
                    }
                    IconButton(onClick = { if (!isLoading) onDismiss() }) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = "Close",
                            tint = WarmOffWhite
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Error message
                if (errorMessage.isNotEmpty()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = BlushPink.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Error,
                                contentDescription = null,
                                tint = BlushPink,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = errorMessage,
                                color = WarmOffWhite,
                                fontSize = 13.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Title Field
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    placeholder = { Text("e.g., Street Maintenance, Lost Pet") },
                    leadingIcon = {
                        Icon(Icons.Default.Title, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GentleLavender,
                        focusedLabelColor = GentleLavender,
                        focusedLeadingIconColor = GentleLavender,
                        unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                        unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                        unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                        focusedTextColor = WarmOffWhite,
                        unfocusedTextColor = WarmOffWhite,
                        cursorColor = GentleLavender,
                        focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                        unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Category Dropdown
                ExposedDropdownMenuBox(
                    expanded = categoryExpanded,
                    onExpandedChange = { if (!isLoading) categoryExpanded = !categoryExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedCategory,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Category") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded)
                        },
                        leadingIcon = {
                            Icon(Icons.Default.Category, contentDescription = null)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SkyBlue,
                            focusedLabelColor = SkyBlue,
                            focusedLeadingIconColor = SkyBlue,
                            unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                            unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                            unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                            focusedTextColor = WarmOffWhite,
                            unfocusedTextColor = WarmOffWhite,
                            focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                            unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = categoryExpanded,
                        onDismissRequest = { categoryExpanded = false },
                        modifier = Modifier.background(SoftCharcoal)
                    ) {
                        categories.forEach { category ->
                            DropdownMenuItem(
                                text = { Text(category, color = WarmOffWhite) },
                                onClick = {
                                    selectedCategory = category
                                    categoryExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Priority Dropdown
                ExposedDropdownMenuBox(
                    expanded = priorityExpanded,
                    onExpandedChange = { if (!isLoading) priorityExpanded = !priorityExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedPriority,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Priority") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = priorityExpanded)
                        },
                        leadingIcon = {
                            Icon(Icons.Default.PriorityHigh, contentDescription = null)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BlushPink,
                            focusedLabelColor = BlushPink,
                            focusedLeadingIconColor = BlushPink,
                            unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                            unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                            unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                            focusedTextColor = WarmOffWhite,
                            unfocusedTextColor = WarmOffWhite,
                            focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                            unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = priorityExpanded,
                        onDismissRequest = { priorityExpanded = false },
                        modifier = Modifier.background(SoftCharcoal)
                    ) {
                        priorities.forEach { priority ->
                            DropdownMenuItem(
                                text = { Text(priority, color = WarmOffWhite) },
                                onClick = {
                                    selectedPriority = priority
                                    priorityExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Message Field
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Message") },
                    placeholder = { Text("Share the details...") },
                    leadingIcon = {
                        Icon(Icons.Default.Message, contentDescription = null)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SoftMintGreen,
                        focusedLabelColor = SoftMintGreen,
                        focusedLeadingIconColor = SoftMintGreen,
                        unfocusedBorderColor = WarmOffWhite.copy(alpha = 0.3f),
                        unfocusedLabelColor = WarmOffWhite.copy(alpha = 0.6f),
                        unfocusedLeadingIconColor = WarmOffWhite.copy(alpha = 0.6f),
                        focusedTextColor = WarmOffWhite,
                        unfocusedTextColor = WarmOffWhite,
                        cursorColor = SoftMintGreen,
                        focusedContainerColor = SoftCharcoal.copy(alpha = 0.3f),
                        unfocusedContainerColor = SoftCharcoal.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    maxLines = 6
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Create Button
                Button(
                    onClick = {
                        if (title.isBlank()) {
                            errorMessage = "Please enter a title"
                            return@Button
                        }
                        if (message.isBlank()) {
                            errorMessage = "Please enter a message"
                            return@Button
                        }

                        isLoading = true
                        errorMessage = ""

                        scope.launch {
                            val announcement = Announcement(
                                userId = userId,
                                title = title.trim(),
                                message = message.trim(),
                                category = selectedCategory,
                                priority = selectedPriority
                            )

                            val result = onCreateAnnouncement(announcement)
                            isLoading = false

                            if (result.isSuccess) {
                                onDismiss()
                            } else {
                                errorMessage = result.exceptionOrNull()?.message
                                    ?: "Failed to post announcement"
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GentleLavender,
                        contentColor = SoftCharcoal,
                        disabledContainerColor = GentleLavender.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = SoftCharcoal,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            Icons.Default.Campaign,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Post Announcement",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Cancel Button
                OutlinedButton(
                    onClick = { if (!isLoading) onDismiss() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !isLoading,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = WarmOffWhite
                    ),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    Text(
                        "Cancel",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}