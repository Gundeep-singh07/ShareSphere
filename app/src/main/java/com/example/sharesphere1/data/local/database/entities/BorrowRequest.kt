package com.example.sharesphere1.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "borrow_requests")
data class BorrowRequest(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int, // Requester's user ID
    val title: String,
    val description: String,
    val category: String, // Tools, Books, Electronics, Sports, Kitchen, Other
    val urgency: String, // Low, Medium, High
    val status: String = "OPEN", // OPEN, FULFILLED, CANCELLED
    val createdAt: Long = System.currentTimeMillis()
)