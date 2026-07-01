package com.example.workermanagementapp.data.local.entity
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "advances")
data class Advance(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val workerId: Int,

    val amount: Double,

    val reason: String,

    val date: String
)