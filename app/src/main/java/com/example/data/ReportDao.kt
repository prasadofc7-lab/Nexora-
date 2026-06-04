package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportDao {
    @Query("SELECT * FROM reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<ReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: ReportEntity)

    @Query("UPDATE reports SET isSynced = :isSynced WHERE id = :id")
    suspend fun updateReportSyncStatus(id: Int, isSynced: Boolean)

    @Query("SELECT * FROM reports WHERE isSynced = 0")
    suspend fun getPendingReports(): List<ReportEntity>

    @Query("DELETE FROM reports")
    suspend fun deleteAllReports()
}
