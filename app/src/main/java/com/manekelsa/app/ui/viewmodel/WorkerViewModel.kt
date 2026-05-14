package com.manekelsa.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.manekelsa.app.data.model.Availability
import com.manekelsa.app.data.model.AvailabilityStatus
import com.manekelsa.app.data.repository.WorkerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class WorkerViewModel @Inject constructor(
    private val workerRepository: WorkerRepository
) : ViewModel() {

    private val _availabilityStatus = MutableStateFlow(AvailabilityStatus.OFFLINE)
    val availabilityStatus: StateFlow<AvailabilityStatus> = _availabilityStatus

    fun toggleAvailability(userId: String, isAvailable: Boolean) {
        val newStatus = if (isAvailable) AvailabilityStatus.AVAILABLE else AvailabilityStatus.OFFLINE
        _availabilityStatus.value = newStatus
        
        workerRepository.updateAvailability(
            Availability(
                userId = userId,
                status = newStatus,
                timestamp = System.currentTimeMillis()
            )
        )
    }
}
