package com.example.sharesphere1.data.local.database.dao

import androidx.room.*
import com.example.sharesphere1.data.local.database.entities.BorrowRequest
import kotlinx.coroutines.flow.Flow

@Dao
interface BorrowRequestDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRequest(request: BorrowRequest): Long

    @Update
    suspend fun updateRequest(request: BorrowRequest)

    @Delete
    suspend fun deleteRequest(request: BorrowRequest)

    @Query("SELECT * FROM borrow_requests WHERE userId = :userId ORDER BY createdAt DESC")
    fun getUserRequests(userId: Int): Flow<List<BorrowRequest>>

    @Query("SELECT * FROM borrow_requests WHERE status = 'OPEN' AND userId != :currentUserId ORDER BY createdAt DESC")
    fun getOpenRequests(currentUserId: Int): Flow<List<BorrowRequest>>

    @Query("SELECT * FROM borrow_requests WHERE id = :requestId")
    suspend fun getRequestById(requestId: Int): BorrowRequest?

    @Query("SELECT * FROM borrow_requests WHERE status = 'OPEN' ORDER BY createdAt DESC")
    fun getAllOpenRequests(): Flow<List<BorrowRequest>>
}