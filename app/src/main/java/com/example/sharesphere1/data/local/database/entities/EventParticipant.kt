package com.example.sharesphere1.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "event_participants")
data class EventParticipant(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val eventId: Int, // Event ID
    val userId: Int, // Participant's user ID
    val joinedAt: Long = System.currentTimeMillis()
)