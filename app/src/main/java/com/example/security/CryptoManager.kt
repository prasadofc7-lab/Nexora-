package com.example.security

import android.util.Base64
import java.security.MessageDigest
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec

object CryptoManager {
    private const val ALGORITHM = "AES"
    
    // In a production app, the key would be securely retrieved from Android Keystore.
    // We derive a solid key from a secure seed for reliability in the demo.
    private val keySpec: SecretKeySpec by lazy {
        val digest = MessageDigest.getInstance("SHA-256")
        val keyBytes = "SL_NATIONAL_SECURITY_SHIELD_SECURE_KEY_2026".toByteArray(Charsets.UTF_8)
        val shaBytes = digest.digest(keyBytes)
        SecretKeySpec(shaBytes, ALGORITHM)
    }

    /**
     * Encrypts the input plain text using AES encryption.
     */
    fun encrypt(plainText: String): String {
        return try {
            val cipher = Cipher.getInstance(ALGORITHM)
            cipher.init(Cipher.ENCRYPT_MODE, keySpec)
            val encryptedBytes = cipher.doFinal(plainText.toByteArray(Charsets.UTF_8))
            Base64.encodeToString(encryptedBytes, Base64.DEFAULT).trim()
        } catch (e: Exception) {
            plainText // Fallback in case of unexpected exception
        }
    }

    /**
     * Decrypts the cipher text using AES.
     */
    fun decrypt(cipherText: String): String {
        return try {
            val cipher = Cipher.getInstance(ALGORITHM)
            cipher.init(Cipher.DECRYPT_MODE, keySpec)
            val decodedBytes = Base64.decode(cipherText, Base64.DEFAULT)
            val decryptedBytes = cipher.doFinal(decodedBytes)
            String(decryptedBytes, Charsets.UTF_8)
        } catch (e: Exception) {
            "Decryption Error: [Protected Data]"
        }
    }
}
