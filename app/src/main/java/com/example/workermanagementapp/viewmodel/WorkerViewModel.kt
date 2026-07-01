package com.example.workermanagementapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workermanagementapp.data.local.entity.Worker
import com.example.workermanagementapp.data.repository.WorkerRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WorkerViewModel(
    private val repository: WorkerRepository
) : ViewModel() {


    val workers = repository.workers
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun getWorkerById(
        workerId: Int
    ) = repository.getWorkerById(workerId)

    fun addWorker(
        name: String,
        phone: String,
        dailySalary: Double,
    ) {
        viewModelScope.launch {
            repository.addWorker(
                Worker(
                    name = name,
                    phone = phone,
                    dailySalary = dailySalary
                )
            )
        }

    }

    fun updateWorker(worker: Worker) {
        viewModelScope.launch {
            repository.updateWorker(worker)
        }
    }

    fun deleteWorker(worker: Worker) {
        viewModelScope.launch {
            repository.deleteWorker(worker)
        }
    }
}