package com.example.sharesphere1.data.local.database.dao

import androidx.room.*
import com.example.sharesphere1.data.local.database.entities.Item
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: Item): Long

    @Update
    suspend fun updateItem(item: Item)

    @Delete
    suspend fun deleteItem(item: Item)

    @Query("SELECT * FROM items WHERE userId = :userId ORDER BY createdAt DESC")
    fun getUserItems(userId: Int): Flow<List<Item>>

    @Query("SELECT * FROM items WHERE isAvailable = 1 AND userId != :currentUserId ORDER BY createdAt DESC")
    fun getAvailableItems(currentUserId: Int): Flow<List<Item>>

    @Query("SELECT * FROM items WHERE id = :itemId")
    suspend fun getItemById(itemId: Int): Item?

    @Query("SELECT * FROM items WHERE category = :category AND isAvailable = 1 AND userId != :currentUserId ORDER BY createdAt DESC")
    fun getItemsByCategory(category: String, currentUserId: Int): Flow<List<Item>>

    @Query("SELECT * FROM items")
    fun getAllItems(): Flow<List<Item>>
}