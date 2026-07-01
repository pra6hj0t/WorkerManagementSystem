package com.example.workermanagementapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.workermanagementapp.data.repository.AttendanceRepository
import com.example.workermanagementapp.data.repository.WorkerRepository

class WorkerDetailsViewModel(
    workerId: Int,
    workerRepository: WorkerRepository,
    attendanceRepository: AttendanceRepository
) : ViewModel() {

    val worker =
        workerRepository.getWorkerById(workerId)

    val attendance =
        attendanceRepository.getAttendanceByWorker(workerId)
}