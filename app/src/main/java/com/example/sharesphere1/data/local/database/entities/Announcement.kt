package com.example.sharesphere1.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "announcements")
data class Announcement(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int, // Creator's user ID
    val title: String,
    val message: String,
    val category: String, // General, Urgent, Info, Warning
    val priority: String, // Low, Medium, High
    val createdAt: Long = System.currentTimeMillis()
)