package com.example.workermanagementapp.data.repository

import com.example.workermanagementapp.data.local.dao.WorkerDao
import com.example.workermanagementapp.data.local.entity.Worker

class WorkerRepository(
    private val workerDao: WorkerDao
) {

    val workers = workerDao.getAllWorkers()

    suspend fun addWorker(worker: Worker) {
        workerDao.insertWorker(worker)

    }

    suspend fun deleteWorker(worker: Worker) {
        workerDao.deleteWorker(worker)
    }

    suspend fun updateWorker(worker: Worker) {
        workerDao.updateWorker(worker)
    }
    fun getWorkerById(
        workerId: Int
    ) = workerDao.getWorkerById(workerId)

}

