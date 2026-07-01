package com.example.workermanagementapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.workermanagementapp.data.repository.AdvanceRepository

class AdvanceViewModelFactory(
    private val repository: AdvanceRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                AdvanceViewModel::class.java
            )
        ) {

            @Suppress("UNCHECKED_CAST")
            return AdvanceViewModel(
                repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}