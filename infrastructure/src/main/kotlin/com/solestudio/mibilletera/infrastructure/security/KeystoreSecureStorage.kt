package com.solestudio.mibilletera.infrastructure.security

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.solestudio.mibilletera.domain.port.SecureStoragePort
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * [SecureStoragePort] backed by [EncryptedSharedPreferences] with a key
 * generated and held in the Android Keystore (AES-256-GCM), per the spec's
 * OWASP Mobile Top 10 requirement to never store secrets in plain text.
 * Holds things like the future DB passphrase, PIN hash and refresh tokens.
 */
class KeystoreSecureStorage @Inject constructor(
    @ApplicationContext private val context: Context,
) : SecureStoragePort {

    private val preferences: SharedPreferences by lazy {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        EncryptedSharedPreferences.create(
            context,
            PREFERENCES_FILE_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
        )
    }

    override suspend fun putString(key: String, value: String) = withContext(Dispatchers.IO) {
        preferences.edit().putString(key, value).apply()
    }

    override suspend fun getString(key: String): String? = withContext(Dispatchers.IO) {
        preferences.getString(key, null)
    }

    override suspend fun remove(key: String) = withContext(Dispatchers.IO) {
        preferences.edit().remove(key).apply()
    }

    private companion object {
        const val PREFERENCES_FILE_NAME = "mibilletera_secure_prefs"
    }
}
