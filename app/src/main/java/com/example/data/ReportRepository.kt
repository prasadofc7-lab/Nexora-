package com.example.data

import kotlinx.coroutines.flow.Flow

class ReportRepository(private val reportDao: ReportDao) {
    
    val allReports: Flow<List<ReportEntity>> = reportDao.getAllReports()

    suspend fun insertReport(report: ReportEntity) {
        reportDao.insertReport(report)
    }

    suspend fun updateReportSyncStatus(id: Int, isSynced: Boolean) {
        reportDao.updateReportSyncStatus(id, isSynced)
    }

    suspend fun getPendingReports(): List<ReportEntity> {
        return reportDao.getPendingReports()
    }

    suspend fun clearAllData() {
        reportDao.deleteAllReports()
    }
}
