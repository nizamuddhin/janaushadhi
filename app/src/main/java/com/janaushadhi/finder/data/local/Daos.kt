package com.janaushadhi.finder.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.janaushadhi.data.local.TrackedMedicineEntity
import com.example.janaushadhi.data.local.ReminderEntity

@Dao
interface MedicineDao {
    @Query("SELECT * FROM tracked_medicines")
    fun getAllMedicines(): Flow<List<TrackedMedicineEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicine(medicine: TrackedMedicineEntity)

    @Delete
    suspend fun deleteMedicine(medicine: TrackedMedicineEntity)
}

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminders")
    fun getAllReminders(): Flow<List<ReminderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: ReminderEntity)

    @Update
    suspend fun updateReminder(reminder: ReminderEntity)

    @Delete
    suspend fun deleteReminder(reminder: ReminderEntity)
}
