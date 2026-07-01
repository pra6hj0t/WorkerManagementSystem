package com.example.workermanagementapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.workermanagementapp.data.local.entity.Worker
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkerDao{
    @Insert
    suspend fun insertWorker(worker: Worker)

    @Update
    suspend fun updateWorker(worker: Worker)

    @Delete
    suspend fun deleteWorker(worker: Worker)

    @Query("SELECT * FROM workers ORDER BY name ASC")
    fun getAllWorkers(): Flow<List<Worker>>

    @Query("SELECT * FROM workers WHERE id = :workerId")
    fun getWorkerById(
        workerId: Int
    ): Flow<Worker>


}