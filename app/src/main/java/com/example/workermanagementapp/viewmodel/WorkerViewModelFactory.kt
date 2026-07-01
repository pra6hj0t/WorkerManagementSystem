
package com.example.workermanagementapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.workermanagementapp.data.repository.WorkerRepository

class WorkerViewModelFactory(
    private val repository: WorkerRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(WorkerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WorkerViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}