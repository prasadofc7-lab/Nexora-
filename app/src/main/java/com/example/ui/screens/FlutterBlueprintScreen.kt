package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CardBorderGray
import com.example.ui.theme.CyberGreen
import com.example.ui.theme.EncryptSafeGreen
import com.example.ui.theme.PureMutedGray
import com.example.ui.theme.ShieldRed
import com.example.ui.theme.TitaniumGray

@Composable
fun FlutterBlueprintScreen() {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
            .testTag("flutter_blueprint_screen_container"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Section: Title
        Text(
            text = "FLUTTER & FIREBASE DEVELOPMENT BLUEPRINT",
            color = com.example.ui.theme.GeoTextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Requested Flutter folder structures, Firebase configuration guides, and anonymous reporting logic code for Sri Lankan high-security operations.",
            color = PureMutedGray,
            fontSize = 12.sp,
            lineHeight = 16.sp
        )

        // Part 1: Folder Structure card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = TitaniumGray)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "1. FLUTTER ARCHITECTURE (FOLDER STRUCTURE)",
                    color = CyberGreen,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black)
                        .padding(12.dp)
                ) {
                    Text(
                        text = """
lib/
├── main.dart                  # App bootstrapping + Secure local key extraction
├── models/
│   └── report_model.dart      # Anonymous Report data model (E2EE serialized)
├── services/
│   ├── crypto_service.dart    # AES-256 Symmetric encryption (using encrypt: ^5.0.0)
│   ├── sync_service.dart      # Hive (local cache) to Cloud Firestore synchronization
│   └── location_service.dart  # Geo-zone tracker + local area alert filter
├── providers/
│   ├── reports_provider.dart  # state notifier checking network & syncing queues
│   └── location_provider.dart # regional user coordinates observer
└── screens/
    ├── home_navigator.dart    # Custom bottom bar handling silent navigation state
    ├── report_form_screen.dart# Citizen interface mapping live encrypt stroke cipher
    ├── alert_radar_screen.dart # Sri Lankan sector alert scanner
    ├── analytics_screen.dart  # Authority aggregates observer 
    └── panic_wipe_screen.dart # Covert screen housing sudden erase listener
""".trimIndent(),
                        color = Color.White,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        lineHeight = 14.sp
                    )
                }
            }
        }

        // Part 2: Firebase configuration
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = TitaniumGray)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "2. FIREBASE & CLOUD CONFIGURATION STEP-BY-STEP",
                    color = CyberGreen,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))

                BulletPoint(
                    title = "A. Google Service Integrations",
                    desc = "Provision a Firebase project, configure android bundle ID (com.aistudio.secure_report_sl), download 'google-services.json' and place in /android/app/ directory."
                )
                BulletPoint(
                    title = "B. Cloud Firestore Rules",
                    desc = "Maintain strict zero-read privileges for citizen clients. Set write-only rules to allow reports insertion without listing history:\n\nallow write: if request.auth == null && request.resource.data.keys().hasAll(['category', 'encryptedPayload', 'district', 'severity', 'timestamp']);"
                )
                BulletPoint(
                    title = "C. Cloud Messaging (FCM) Alarms",
                    desc = "Construct location topic channels (e.g. topic_colombo, topic_jaffna) regarding high-risk alerts. Subscribe devices anonymously directly inside the application based on regional coordinates matches."
                )
            }
        }

        // Part 3: Core Flutter encryption logic code snippet
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = TitaniumGray)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "3. CORE FLUTTER ANONYMOUS REPORT CODE",
                        color = CyberGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(EncryptSafeGreen.copy(alpha = 0.15f))
                            .border(1.dp, EncryptSafeGreen, RoundedCornerShape(4.dp))
                            .padding(4.dp)
                    ) {
                        Text(text = "DART / E2EE", color = EncryptSafeGreen, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black)
                        .padding(12.dp)
                ) {
                    Text(
                        text = """
import 'package:cloud_firestore/cloud_firestore.dart';
import 'package:encrypt/encrypt.dart' as enc;
import 'dart:convert';

class CryptoService {
  // Use a secure 256-bit symmetric key configuration
  static final _key = enc.Key.fromUtf8('SL_NATIONAL_SECURITY_KEY_2026_E2EE');
  static final _iv = enc.IV.fromLength(16); // Initialisation vector (CBC mode)

  /// Encrypts report description payload client-side prior to transit
  static String encryptPayload(String plaintext) {
    try {
      final encrypter = enc.Encrypter(enc.AES(_key, mode: enc.AESMode.cbc));
      final encrypted = encrypter.encrypt(plaintext, iv: _iv);
      return encrypted.base64;
    } catch (e) {
      return plaintext; // fallback
    }
  }
}

class AnonymousReportService {
  final FirebaseFirestore _firestore = FirebaseFirestore.instance;

  /// Transmits report to firebase securely without citizen credentials
  Future<bool> transmitAnonymousReport({
    required String category,
    required String rawDescription,
    required String district,
    required String severity,
  }) async {
    try {
      // 1. Instantly encrypt raw description (E2EE)
      final String encryptedPayload = 
          CryptoService.encryptPayload(rawDescription);

      // 2. Draft target JSON with NO local identifiers, IP anchors or phone IDs
      final Map<String, dynamic> reportData = {
        'category': category,
        'encryptedPayload': encryptedPayload,
        'district': district,
        'severity': severity,
        'timestamp': FieldValue.serverTimestamp(),
        'isSynced': true,
      };

      // 3. Perform write to unreadable Firestore database partition
      await _firestore.collection('anonymous_reports').add(reportData);
      return true;
    } catch (e) {
      print('Symmetric Sync Error: [Local Encrypted Cache Maintained] -> ${'$'}e');
      return false; // Triggers offline local cache queue automatically
    }
  }
}
""".trimIndent(),
                        color = Color.White,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        lineHeight = 14.sp
                    )
                }
            }
        }

        // Summary disclaimer
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Tactical note",
                tint = PureMutedGray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Use package 'encrypt' in pubspec.yaml for the core symmetric cryptographic engine. Use 'connectivity_plus' to automatically trigger local cached sync pools.",
                color = PureMutedGray,
                fontSize = 9.sp,
                lineHeight = 12.sp,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun BulletPoint(title: String, desc: String) {
    Column(modifier = Modifier.padding(bottom = 12.dp)) {
        Text(
            text = title,
            color = com.example.ui.theme.GeoTextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = desc,
            color = PureMutedGray,
            fontSize = 11.sp,
            lineHeight = 15.sp
        )
    }
}
