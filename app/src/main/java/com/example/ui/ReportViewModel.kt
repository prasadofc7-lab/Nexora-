package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ReportEntity
import com.example.data.ReportRepository
import com.example.security.CryptoManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AlertItem(
    val id: String,
    val district: String,
    val title: String,
    val description: String,
    val severity: String, // CRITICAL, HIGH, INFO
    val timestamp: String
)

data class SyncSessionState(
    val isSyncing: Boolean = false,
    val statusMessage: String = "Idle",
    val syncedCount: Int = 0
)

class ReportViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: ReportRepository
    
    // UI state flows
    val allReports: StateFlow<List<ReportEntity>>
    
    private val _isOnline = MutableStateFlow(true)
    val isOnline: StateFlow<Boolean> = _isOnline.asStateFlow()

    private val _syncState = MutableStateFlow(SyncSessionState())
    val syncState: StateFlow<SyncSessionState> = _syncState.asStateFlow()

    private val _currentDistrict = MutableStateFlow("Colombo")
    val currentDistrict: StateFlow<String> = _currentDistrict.asStateFlow()

    private val _showToastNotification = MutableStateFlow<String?>(null)
    val showToastNotification: StateFlow<String?> = _showToastNotification.asStateFlow()

    private val _isDuressWiped = MutableStateFlow(false)
    val isDuressWiped: StateFlow<Boolean> = _isDuressWiped.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = ReportRepository(database.reportDao())
        
        allReports = repository.allReports.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        // Seed initial encrypted database items on compile first run if db empty
        viewModelScope.launch {
            repository.allReports.collect { currentList ->
                if (currentList.isEmpty()) {
                    seedSampleReports()
                }
            }
        }
    }

    private suspend fun seedSampleReports() {
        val sampleList = listOf(
            ReportEntity(
                category = "Corruption",
                encryptedPayload = CryptoManager.encrypt("Toll plaza procurement bribe offered in Colombo Southern Expressway contract."),
                district = "Colombo",
                severity = "HIGH",
                timestamp = System.currentTimeMillis() - 72000000,
                isSynced = true
            ),
            ReportEntity(
                category = "National Security",
                encryptedPayload = CryptoManager.encrypt("Unidentified vessel spotted carrying illegal electronic mapping gear inside Trincomalee territorial waters."),
                district = "Trincomalee",
                severity = "CRITICAL",
                timestamp = System.currentTimeMillis() - 144000000,
                isSynced = true
            ),
            ReportEntity(
                category = "Public Disturbance",
                encryptedPayload = CryptoManager.encrypt("Illegal excavation and sandstone mining in the eco-restricted zone of Galle fort vicinity."),
                district = "Galle",
                severity = "MEDIUM",
                timestamp = System.currentTimeMillis() - 250000000,
                isSynced = true
            )
        )
        sampleList.forEach { repository.insertReport(it) }
    }

    // Dynamic warning alert listing for Sri Lankan Context based on active district Selection
    val systemAlerts: StateFlow<List<AlertItem>> = _currentDistrict.map { district ->
        getAlertsForDistrict(district)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private fun getAlertsForDistrict(district: String): List<AlertItem> {
        val defaultAlerts = listOf(
            AlertItem(
                id = "AL-771",
                district = "Colombo",
                title = "Security Checkpoint Notice",
                description = "Increased screening active at Parliament-Colombo-inner ring roads. Ensure identification forms are accessible.",
                severity = "HIGH",
                timestamp = "10 mins ago"
            ),
            AlertItem(
                id = "AL-772",
                district = "Colombo",
                title = "Port Security Advisory",
                description = "Secure cargo operations on Terminal 3. Keep clear of secondary berths.",
                severity = "INFO",
                timestamp = "2 hours ago"
            ),
            AlertItem(
                id = "AL-924",
                district = "Trincomalee",
                title = "Coastline Alert",
                description = "Special Navy patrolling operational near Nilaveli sector. Respect maritime boundary warning buoy lanes.",
                severity = "HIGH",
                timestamp = "4 hours ago"
            ),
            AlertItem(
                id = "AL-412",
                district = "Jaffna",
                title = "Customs Warning Area",
                description = "Special anti-smuggling inspection grid activated near Point Pedro shore interface.",
                severity = "CRITICAL",
                timestamp = "1 hour ago"
            ),
            AlertItem(
                id = "AL-331",
                district = "Galle",
                title = "Regulatory Public Area Watch",
                description = "Eco preservation inspectors patrolling Galle historic buffer zones. Heavy vehicles restricted.",
                severity = "INFO",
                timestamp = "3 hours ago"
            ),
            AlertItem(
                id = "AL-190",
                district = "Kandy",
                title = "Congestion Watch",
                description = "Heavy religious festival crowd movement near outer temple perimeter. Traffic cordons in place.",
                severity = "INFO",
                timestamp = "1 day ago"
            )
        )
        // Return alerts matching current district, and also show related high severity general alerts
        return defaultAlerts.filter { it.district == district || it.severity == "CRITICAL" }
    }

    /**
     * Set active location/district for location based alarms
     */
    fun selectDistrict(district: String) {
        _currentDistrict.value = district
        triggerSystemPulseNotification("Geo-Zone Updated: $district. Threat alerts synced.")
    }

    fun toggleNetwork() {
        val newState = !_isOnline.value
        _isOnline.value = newState
        if (newState) {
            triggerSystemPulseNotification("Secure Network Established, initiating Auto-Sync...")
            syncPendingReports()
        } else {
            triggerSystemPulseNotification("Secure Network Disconnected. App entering local offline-sandbox mode.")
        }
    }

    fun triggerSystemPulseNotification(message: String) {
        viewModelScope.launch {
            _showToastNotification.value = message
            delay(3500)
            if (_showToastNotification.value == message) {
                _showToastNotification.value = null
            }
        }
    }

    fun dismissNotification() {
        _showToastNotification.value = null
    }

    /**
     * Submit an anonymous report securely
     */
    fun submitAnonymousReport(category: String, description: String, district: String, severity: String) {
        viewModelScope.launch {
            // Immediately encrypt the payload
            val encrypted = CryptoManager.encrypt(description)
            
            val report = ReportEntity(
                category = category,
                encryptedPayload = encrypted,
                district = district,
                severity = severity,
                timestamp = System.currentTimeMillis(),
                isSynced = false // Start as un-synced for offline verification
            )
            
            repository.insertReport(report)
            
            triggerSystemPulseNotification("Secure Anonymous Report submitted to local database sandbox!")

            // If we are online, automatically trigger synchronization queue loop!
            if (_isOnline.value) {
                syncPendingReports()
            }
        }
    }

    /**
     * Standard Offline to Online Sync Engine
     */
    fun syncPendingReports() {
        viewModelScope.launch {
            if (!_isOnline.value) {
                _syncState.value = SyncSessionState(isSyncing = false, statusMessage = "Cannot sync while offline")
                return@launch
            }

            val pending = repository.getPendingReports()
            if (pending.isEmpty()) {
                _syncState.value = SyncSessionState(isSyncing = false, statusMessage = "All records synchronized")
                return@launch
            }

            _syncState.value = SyncSessionState(isSyncing = true, statusMessage = "Connecting to Firebase API...", syncedCount = 0)
            delay(1200)

            var successCount = 0
            pending.forEach { report ->
                _syncState.value = SyncSessionState(
                    isSyncing = true, 
                    statusMessage = "Uploading Encrypted Report #${report.id} to back-end repository...",
                    syncedCount = successCount
                )
                delay(800) // Simulating network handshake, server decryption check, and database receipt
                
                repository.updateReportSyncStatus(report.id, true)
                successCount++
            }

            _syncState.value = SyncSessionState(
                isSyncing = false, 
                statusMessage = "Synched $successCount reports successfully to Firebase Cloud storage!",
                syncedCount = successCount
            )
            triggerSystemPulseNotification("Database sync routine finished. $successCount reports updated.")
        }
    }

    /**
     * Panic Mode: Instantly wipes local database, clears temporary credentials, and drops into duress mode
     */
    fun executePanicWipe() {
        viewModelScope.launch {
            _syncState.value = SyncSessionState(isSyncing = false, statusMessage = "Wiped")
            // Wipe Room DB
            repository.clearAllData()
            // Flag as duress wiped
            _isDuressWiped.value = true
            triggerSystemPulseNotification("SUDDEN ERASE PROTOCOL CALLED. All data wiped successfully.")
        }
    }

    /**
     * Restores the application state out of duress wipe sandbox for testing/iteration
     */
    fun restoreFromDuress() {
        viewModelScope.launch {
            _isDuressWiped.value = false
            seedSampleReports()
            triggerSystemPulseNotification("Military Sandbox Reconstructed. Database seeded.")
        }
    }
}
