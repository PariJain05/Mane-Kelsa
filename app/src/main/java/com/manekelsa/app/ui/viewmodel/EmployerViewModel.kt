package com.manekelsa.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.manekelsa.app.data.Result
import com.manekelsa.app.data.model.User
import com.manekelsa.app.data.repository.WorkerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EmployerViewModel @Inject constructor(
    private val workerRepository: WorkerRepository
) : ViewModel() {

    private val _workers = MutableStateFlow<List<User>>(emptyList())
    val workers: StateFlow<List<User>> = _workers

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        fetchNearbyWorkers()
    }

    fun fetchNearbyWorkers() {
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = workerRepository.getNearbyWorkers()) {
                is Result.Success -> _workers.value = result.data
                is Result.Error -> _workers.value = emptyList()
                else -> {}
            }
            _isLoading.value = false
        }
    }
}
