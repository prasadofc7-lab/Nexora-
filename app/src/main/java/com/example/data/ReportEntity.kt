package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String,
    val encryptedPayload: String, // Encrypted content of the report (description)
    val district: String,        // Location category (e.g. Colombo, Galle, Jaffna, Kandy)
    val severity: String,        // Severity tag (CRITICAL, HIGH, MEDIUM, LOW)
    val timestamp: Long,         // Date reporting occurred
    val isSynced: Boolean = false, // Sync queue tracker for offline-first design
    val attachmentPlaceholder: String? = null // Attachment name if simulated
)
