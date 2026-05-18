package com.example.janaushadhi.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracked_medicines")
data class TrackedMedicineEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val genericName: String,
    val dosage: String,
    val frequency: String,
    val quantity: String = "50 tablets"
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val medicineId: Int,
    val medicineName: String,
    val timeInMillis: Long,
    val instructions: String,
    val isEnabled: Boolean = true
)
