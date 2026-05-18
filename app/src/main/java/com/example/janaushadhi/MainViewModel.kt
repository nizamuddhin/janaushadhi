package com.example.janaushadhi

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.janaushadhi.data.Store
import com.example.janaushadhi.data.local.AppDatabase
import com.example.janaushadhi.data.local.ReminderEntity
import com.example.janaushadhi.data.local.TrackedMedicineEntity
import com.example.janaushadhi.data.remote.PlacesStoreRepository
import com.example.janaushadhi.workers.ReminderWorker
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val medicineDao = database.medicineDao()
    private val reminderDao = database.reminderDao()
    private val workManager = WorkManager.getInstance(application)

    private val _nearbyStores = MutableStateFlow<List<Store>>(emptyList())
    val nearbyStores: StateFlow<List<Store>> = _nearbyStores.asStateFlow()

    private val _isLoadingStores = MutableStateFlow(false)
    val isLoadingStores: StateFlow<Boolean> = _isLoadingStores.asStateFlow()

    val trackedMedicines = medicineDao.getAllMedicines()
    val reminders = reminderDao.getAllReminders()

    fun fetchNearbyStores(location: LatLng) {
        viewModelScope.launch {
            _isLoadingStores.value = true
            val stores = PlacesStoreRepository.fetchNearbyStores(location, 5.0)
            _nearbyStores.value = stores
            _isLoadingStores.value = false
        }
    }

    fun scheduleMedicineReminder(medicineName: String, timeInMillis: Long, instructions: String) {
        viewModelScope.launch {
            val reminder = ReminderEntity(
                medicineId = 0,
                medicineName = medicineName,
                timeInMillis = timeInMillis,
                instructions = instructions
            )
            reminderDao.insertReminder(reminder)

            val delay = timeInMillis - System.currentTimeMillis()
            if (delay > 0) {
                val data = Data.Builder()
                    .putString("MEDICINE_NAME", medicineName)
                    .putString("INSTRUCTIONS", instructions)
                    .build()

                val workRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
                    .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                    .setInputData(data)
                    .build()

                workManager.enqueue(workRequest)
            }
        }
    }
}
