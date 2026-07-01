package com.example.workermanagementapp.data.repository

import com.example.workermanagementapp.data.local.dao.AttendanceDao
import com.example.workermanagementapp.data.local.entity.Attendance

class AttendanceRepository(
    private val attendanceDao: AttendanceDao
) {

    suspend fun addAttendance(
        attendance: Attendance
    ) {
        attendanceDao.insertAttendance(
            attendance
        )
    }

    fun getAttendanceByDate(
        date: String
    ) = attendanceDao.getAttendanceByDate(date)

    fun getAttendanceByWorker(
        workerId: Int
    ) = attendanceDao.getAttendanceByWorker(workerId)
}