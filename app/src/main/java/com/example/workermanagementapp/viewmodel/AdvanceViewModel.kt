package com.example.workermanagementapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workermanagementapp.data.local.entity.Advance
import com.example.workermanagementapp.data.repository.AdvanceRepository
import kotlinx.coroutines.launch

class AdvanceViewModel(
    private val repository: AdvanceRepository
) : ViewModel() {

    fun addAdvance(
        workerId: Int,
        amount: Double,
        reason: String,
        date: String
    ) {

        viewModelScope.launch {

            repository.addAdvance(
                Advance(
                    workerId = workerId,
                    amount = amount,
                    reason = reason,
                    date = date
                )
            )
        }
    }

    fun deleteAdvance(
        advance: Advance
    ) {
        viewModelScope.launch {
            repository.deleteAdvance(advance)
        }
    }

    fun updateAdvance(
        advance: Advance
    ) {
        viewModelScope.launch {
            repository.updateAdvance(advance)
        }
    }

    fun getAdvancesByWorker(
        workerId: Int
    ) = repository.getAdvancesByWorker(workerId)
}