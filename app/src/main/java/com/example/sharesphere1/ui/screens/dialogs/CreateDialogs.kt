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
import com.example.sharesphere1.data.local.database.entities.BorrowRequest
import com.example.sharesphere1.data.local.database.entities.Item
import com.example.sharesphere1.ui.theme.*
import kotlinx.coroutines.launch

// ========== CREATE ITEM DIALOG ==========
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateItemDialog(
    userId: Int,
    onDismiss: () -> Unit,
    onCreateItem: suspend (Item) -> Result<Long>
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Tools") }
    var expanded by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val categories = listOf("Tools", "Books", "Electronics", "Sports", "Kitchen", "Other")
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
                            text = "Lend an Item",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite
                        )
                        Text(
                            text = "Share what you have",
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
                    label = { Text("Item Name") },
                    placeholder = { Text("e.g., Power Drill, Camera") },
                    leadingIcon = {
                        Icon(Icons.Default.Label, contentDescription = null)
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

                // Category Dropdown
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { if (!isLoading) expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = selectedCategory,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Category") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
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
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier.background(SoftCharcoal)
                    ) {
                        categories.forEach { category ->
                            DropdownMenuItem(
                                text = { Text(category, color = WarmOffWhite) },
                                onClick = {
                                    selectedCategory = category
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Description Field
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description (Optional)") },
                    placeholder = { Text("Tell others about this item...") },
                    leadingIcon = {
                        Icon(Icons.Default.Description, contentDescription = null)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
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
                    maxLines = 5
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Create Button
                Button(
                    onClick = {
                        if (title.isBlank()) {
                            errorMessage = "Please enter an item name"
                            return@Button
                        }

                        isLoading = true
                        errorMessage = ""

                        scope.launch {
                            val item = Item(
                                userId = userId,
                                title = title.trim(),
                                description = description.trim(),
                                category = selectedCategory,
                                isAvailable = true
                            )

                            val result = onCreateItem(item)
                            isLoading = false

                            if (result.isSuccess) {
                                onDismiss()
                            } else {
                                errorMessage = result.exceptionOrNull()?.message
                                    ?: "Failed to create item"
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SoftMintGreen,
                        contentColor = SoftCharcoal,
                        disabledContainerColor = SoftMintGreen.copy(alpha = 0.5f)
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
                            Icons.Default.Check,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Create Item",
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

// ========== CREATE BORROW REQUEST DIALOG ==========
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateBorrowRequestDialog(
    userId: Int,
    onDismiss: () -> Unit,
    onCreateRequest: suspend (BorrowRequest) -> Result<Long>
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Tools") }
    var selectedUrgency by remember { mutableStateOf("Medium") }
    var categoryExpanded by remember { mutableStateOf(false) }
    var urgencyExpanded by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val categories = listOf("Tools", "Books", "Electronics", "Sports", "Kitchen", "Other")
    val urgencies = listOf("Low", "Medium", "High")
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
                            text = "Request to Borrow",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmOffWhite
                        )
                        Text(
                            text = "Find what you need",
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
                    label = { Text("What do you need?") },
                    placeholder = { Text("e.g., Ladder, Tent") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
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
                            focusedBorderColor = SoftMintGreen,
                            focusedLabelColor = SoftMintGreen,
                            focusedLeadingIconColor = SoftMintGreen,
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

                // Urgency Dropdown
                ExposedDropdownMenuBox(
                    expanded = urgencyExpanded,
                    onExpandedChange = { if (!isLoading) urgencyExpanded = !urgencyExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedUrgency,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Urgency") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = urgencyExpanded)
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
                        expanded = urgencyExpanded,
                        onDismissRequest = { urgencyExpanded = false },
                        modifier = Modifier.background(SoftCharcoal)
                    ) {
                        urgencies.forEach { urgency ->
                            DropdownMenuItem(
                                text = { Text(urgency, color = WarmOffWhite) },
                                onClick = {
                                    selectedUrgency = urgency
                                    urgencyExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Description Field
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Additional Details (Optional)") },
                    placeholder = { Text("When do you need it, for what purpose...") },
                    leadingIcon = {
                        Icon(Icons.Default.Description, contentDescription = null)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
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
                    maxLines = 5
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Create Button
                Button(
                    onClick = {
                        if (title.isBlank()) {
                            errorMessage = "Please specify what you need"
                            return@Button
                        }

                        isLoading = true
                        errorMessage = ""

                        scope.launch {
                            val request = BorrowRequest(
                                userId = userId,
                                title = title.trim(),
                                description = description.trim(),
                                category = selectedCategory,
                                urgency = selectedUrgency,
                                status = "OPEN"
                            )

                            val result = onCreateRequest(request)
                            isLoading = false

                            if (result.isSuccess) {
                                onDismiss()
                            } else {
                                errorMessage = result.exceptionOrNull()?.message
                                    ?: "Failed to create request"
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SkyBlue,
                        contentColor = SoftCharcoal,
                        disabledContainerColor = SkyBlue.copy(alpha = 0.5f)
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
                            Icons.Default.Send,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Post Request",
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