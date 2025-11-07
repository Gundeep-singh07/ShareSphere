package com.example.sharesphere1.data.repository

import com.example.sharesphere1.data.local.database.dao.*
import com.example.sharesphere1.data.local.database.entities.*
import kotlinx.coroutines.flow.Flow

class MainRepository(
    private val itemDao: ItemDao,
    private val borrowRequestDao: BorrowRequestDao,
    private val eventDao: EventDao,
    private val announcementDao: AnnouncementDao,
    private val eventParticipantDao: EventParticipantDao
) {
    // ========== ITEMS ==========
    suspend fun createItem(item: Item): Result<Long> {
        return try {
            val id = itemDao.insertItem(item)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateItem(item: Item): Result<Unit> {
        return try {
            itemDao.updateItem(item)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteItem(item: Item): Result<Unit> {
        return try {
            itemDao.deleteItem(item)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getUserItems(userId: Int): Flow<List<Item>> = itemDao.getUserItems(userId)

    fun getAvailableItems(currentUserId: Int): Flow<List<Item>> =
        itemDao.getAvailableItems(currentUserId)

    fun getItemsByCategory(category: String, currentUserId: Int): Flow<List<Item>> =
        itemDao.getItemsByCategory(category, currentUserId)

    suspend fun getItemById(itemId: Int): Item? = itemDao.getItemById(itemId)

    fun getAllItems(): Flow<List<Item>> = itemDao.getAllItems()

    // ========== BORROW REQUESTS ==========
    suspend fun createBorrowRequest(request: BorrowRequest): Result<Long> {
        return try {
            val id = borrowRequestDao.insertRequest(request)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateBorrowRequest(request: BorrowRequest): Result<Unit> {
        return try {
            borrowRequestDao.updateRequest(request)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteBorrowRequest(request: BorrowRequest): Result<Unit> {
        return try {
            borrowRequestDao.deleteRequest(request)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getUserRequests(userId: Int): Flow<List<BorrowRequest>> =
        borrowRequestDao.getUserRequests(userId)

    fun getOpenRequests(currentUserId: Int): Flow<List<BorrowRequest>> =
        borrowRequestDao.getOpenRequests(currentUserId)

    fun getAllOpenRequests(): Flow<List<BorrowRequest>> =
        borrowRequestDao.getAllOpenRequests()

    // ========== EVENTS ==========
    suspend fun createEvent(event: Event): Result<Long> {
        return try {
            val id = eventDao.insertEvent(event)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateEvent(event: Event): Result<Unit> {
        return try {
            eventDao.updateEvent(event)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteEvent(event: Event): Result<Unit> {
        return try {
            eventDao.deleteEvent(event)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getAllEvents(): Flow<List<Event>> = eventDao.getAllEvents()

    fun getUserEvents(userId: Int): Flow<List<Event>> = eventDao.getUserEvents(userId)

    // ========== ANNOUNCEMENTS ==========
    suspend fun createAnnouncement(announcement: Announcement): Result<Long> {
        return try {
            val id = announcementDao.insertAnnouncement(announcement)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateAnnouncement(announcement: Announcement): Result<Unit> {
        return try {
            announcementDao.updateAnnouncement(announcement)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteAnnouncement(announcement: Announcement): Result<Unit> {
        return try {
            announcementDao.deleteAnnouncement(announcement)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getAllAnnouncements(): Flow<List<Announcement>> = announcementDao.getAllAnnouncements()

    fun getUserAnnouncements(userId: Int): Flow<List<Announcement>> =
        announcementDao.getUserAnnouncements(userId)

    // ========== EVENT PARTICIPANTS ==========
    suspend fun joinEvent(eventId: Int, userId: Int): Result<Long> {
        return try {
            val participant = EventParticipant(eventId = eventId, userId = userId)
            val id = eventParticipantDao.insertParticipant(participant)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun leaveEvent(eventId: Int, userId: Int): Result<Unit> {
        return try {
            val participant = eventParticipantDao.getParticipation(eventId, userId)
            if (participant != null) {
                eventParticipantDao.deleteParticipant(participant)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getEventParticipants(eventId: Int): Flow<List<EventParticipant>> =
        eventParticipantDao.getEventParticipants(eventId)

    fun getUserParticipations(userId: Int): Flow<List<EventParticipant>> =
        eventParticipantDao.getUserParticipations(userId)

    fun getParticipantCount(eventId: Int): Flow<Int> =
        eventParticipantDao.getParticipantCount(eventId)
}