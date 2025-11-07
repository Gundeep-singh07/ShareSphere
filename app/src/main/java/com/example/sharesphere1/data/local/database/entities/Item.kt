package com.example.sharesphere1.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int, // Owner's user ID
    val title: String,
    val description: String,
    val category: String, // Tools, Books, Electronics, Sports, Kitchen, Other
    val isAvailable: Boolean = true,
    val borrowerId: Int? = null, // Current borrower's ID
    val dueDate: String? = null, // Due date if borrowed
    val createdAt: Long = System.currentTimeMillis()
)