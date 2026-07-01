package com.example.workermanagementapp.data.repository

import com.example.workermanagementapp.data.local.dao.AdvanceDao
import com.example.workermanagementapp.data.local.entity.Advance

class AdvanceRepository(
    private val advanceDao: AdvanceDao
) {

    suspend fun addAdvance(
        advance: Advance
    ) {
        advanceDao.insertAdvance(advance)
    }

    suspend fun deleteAdvance(
        advance: Advance
    ) {
        advanceDao.deleteAdvance(advance)
    }
    suspend fun updateAdvance(
        advance: Advance
    ) {
        advanceDao.updateAdvance(advance)
    }


    fun getAdvancesByWorker(
        workerId: Int
    ) = advanceDao.getAdvancesByWorker(workerId)
}