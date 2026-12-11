package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.BuildConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "legit_settings")

class SettingsStore(private val context: Context) {
    private val keyBackendUrl = stringPreferencesKey("render_backend_url")
    private val keyLastPhone = stringPreferencesKey("last_mpesa_phone")

    val backendUrlFlow: Flow<String> = context.dataStore.data.map { prefs ->
        val saved = prefs[keyBackendUrl]
        if (saved.isNullOrBlank()) BuildConfig.RENDER_BACKEND_URL else saved
    }

    val lastPhoneFlow: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[keyLastPhone].orEmpty()
    }

    suspend fun saveBackendUrl(url: String) {
        val cleaned = url.trim().trimEnd('/')
        context.dataStore.edit { prefs ->
            prefs[keyBackendUrl] = cleaned
        }
    }

    suspend fun saveLastPhone(phone: String) {
        context.dataStore.edit { prefs ->
            prefs[keyLastPhone] = phone.trim()
        }
    }
}
