package com.example.workermanagementapp.data.local.database


import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.workermanagementapp.data.local.dao.AdvanceDao
import com.example.workermanagementapp.data.local.dao.AttendanceDao
import com.example.workermanagementapp.data.local.dao.WorkerDao
import com.example.workermanagementapp.data.local.entity.Advance
import com.example.workermanagementapp.data.local.entity.Attendance
import com.example.workermanagementapp.data.local.entity.Worker

@Database(
    entities = [Worker::class, Attendance::class, Advance::class],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun workerDao(): WorkerDao

    abstract fun attendanceDao(): AttendanceDao

    abstract fun advanceDao(): AdvanceDao


}