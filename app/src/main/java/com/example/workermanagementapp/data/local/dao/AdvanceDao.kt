package com.example.workermanagementapp.data.local.dao
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.workermanagementapp.data.local.entity.Advance
import kotlinx.coroutines.flow.Flow

@Dao
interface AdvanceDao {

    @Insert
    suspend fun insertAdvance(
        advance: Advance
    )

    @Delete
    suspend fun deleteAdvance(
        advance: Advance
    )

    @Update
    suspend fun updateAdvance(
        advance: Advance
    )

    @Query("""
        SELECT * FROM advances
        WHERE workerId = :workerId
        ORDER BY date DESC
    """)
    fun getAdvancesByWorker(
        workerId: Int
    ): Flow<List<Advance>>
}