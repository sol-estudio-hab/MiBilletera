package com.solestudio.mibilletera.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(name = "mibilletera_settings")

/**
 * Non-sensitive app preferences (e.g. biometric lock enabled). Anything
 * secret (tokens, PIN hash, DB passphrase) belongs in `SecureStoragePort`
 * instead.
 */
class SettingsDataStore @Inject constructor(
    private val context: Context,
) {
    val isBiometricLockEnabled: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[BIOMETRIC_LOCK_ENABLED] ?: false
    }

    suspend fun setBiometricLockEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs -> prefs[BIOMETRIC_LOCK_ENABLED] = enabled }
    }

    private companion object {
        val BIOMETRIC_LOCK_ENABLED = booleanPreferencesKey("biometric_lock_enabled")
    }
}
