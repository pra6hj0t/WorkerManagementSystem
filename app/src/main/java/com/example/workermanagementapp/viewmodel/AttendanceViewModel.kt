package com.example.workermanagementapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workermanagementapp.data.local.entity.Attendance
import com.example.workermanagementapp.data.repository.AttendanceRepository
import kotlinx.coroutines.launch

class AttendanceViewModel(
    private val repository: AttendanceRepository
) : ViewModel() {

    fun markAttendance(
        workerId: Int,
        date: String,
        status: String
    ) {

        viewModelScope.launch {

            repository.addAttendance(
                Attendance(
                    workerId = workerId,
                    date = date,
                    status = status
                )
            )
        }
    }

    fun getAttendanceByDate(
        date: String
    ) = repository.getAttendanceByDate(date)

    fun getAttendanceByWorker(
        workerId: Int
    ) = repository.getAttendanceByWorker(workerId)
}