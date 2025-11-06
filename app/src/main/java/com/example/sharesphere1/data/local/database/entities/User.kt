package com.example.sharesphere1.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val email: String,
    val password: String, // In production, this should be hashed!
    val createdAt: Long = System.currentTimeMillis()
)