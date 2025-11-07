package com.example.sharesphere1.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class Event(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int, // Creator's user ID
    val title: String,
    val description: String,
    val location: String,
    val date: String, // Format: "Nov 15, 2024"
    val time: String, // Format: "2:00 PM"
    val attendeesCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)