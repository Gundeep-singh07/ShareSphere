package com.example.sharesphere1.data.local.database.dao

import androidx.room.*
import com.example.sharesphere1.data.local.database.entities.EventParticipant
import kotlinx.coroutines.flow.Flow

@Dao
interface EventParticipantDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertParticipant(participant: EventParticipant): Long

    @Delete
    suspend fun deleteParticipant(participant: EventParticipant)

    @Query("SELECT * FROM event_participants WHERE eventId = :eventId")
    fun getEventParticipants(eventId: Int): Flow<List<EventParticipant>>

    @Query("SELECT * FROM event_participants WHERE userId = :userId")
    fun getUserParticipations(userId: Int): Flow<List<EventParticipant>>

    @Query("SELECT * FROM event_participants WHERE eventId = :eventId AND userId = :userId")
    suspend fun getParticipation(eventId: Int, userId: Int): EventParticipant?

    @Query("SELECT COUNT(*) FROM event_participants WHERE eventId = :eventId")
    fun getParticipantCount(eventId: Int): Flow<Int>
}