package com.example.sharesphere1.data.local.database.dao

import androidx.room.*
import com.example.sharesphere1.data.local.database.entities.Announcement
import kotlinx.coroutines.flow.Flow

@Dao
interface AnnouncementDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnnouncement(announcement: Announcement): Long

    @Update
    suspend fun updateAnnouncement(announcement: Announcement)

    @Delete
    suspend fun deleteAnnouncement(announcement: Announcement)

    @Query("SELECT * FROM announcements ORDER BY createdAt DESC")
    fun getAllAnnouncements(): Flow<List<Announcement>>

    @Query("SELECT * FROM announcements WHERE userId = :userId ORDER BY createdAt DESC")
    fun getUserAnnouncements(userId: Int): Flow<List<Announcement>>

    @Query("SELECT * FROM announcements WHERE id = :announcementId")
    suspend fun getAnnouncementById(announcementId: Int): Announcement?
}