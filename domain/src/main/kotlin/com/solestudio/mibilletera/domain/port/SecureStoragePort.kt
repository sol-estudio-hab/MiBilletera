package com.solestudio.mibilletera.domain.port

/**
 * Abstracts secure key/value storage backed by the Android Keystore
 * (EncryptedSharedPreferences). Used for the database passphrase, PIN hash,
 * and refresh tokens. Implemented by
 * `infrastructure/security/KeystoreSecureStorage`.
 */
interface SecureStoragePort {
    suspend fun putString(key: String, value: String)
    suspend fun getString(key: String): String?
    suspend fun remove(key: String)
}
