package com.example.workermanagementapp.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "attendance",
    indices = [
        Index(
            value = ["workerId", "date"],
            unique = true
        )
    ]
)
data class Attendance(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val workerId: Int,

    val date: String,

    val status: String
)