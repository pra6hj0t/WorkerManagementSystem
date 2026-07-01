package com.example.workermanagementapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.workermanagementapp.data.local.entity.Attendance
import kotlinx.coroutines.flow.Flow

@Dao
interface AttendanceDao {
    @Insert(
        onConflict = OnConflictStrategy.REPLACE
    )
    suspend fun insertAttendance(
        attendance: Attendance
    )
    @Query("SELECT * FROM attendance WHERE date = :date")

    fun getAttendanceByDate(date: String): Flow<List<Attendance>>

    @Query("""
    SELECT * FROM attendance
    WHERE workerId = :workerId
    ORDER BY date DESC
""")
    fun getAttendanceByWorker(
        workerId: Int
    ): Flow<List<Attendance>>

}