package com.kimberley.stylemate.data


import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Step 1: Create a DataStore instance
val Context.userPreferencesDataStore by preferencesDataStore(name = "user_preferences")

class UserPreferences(private val context: Context) {

    companion object {
        val SELECTED_GENDER = stringPreferencesKey("selected_gender")
    }

    // Step 2: Save gender
    suspend fun saveGender(gender: String) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs[SELECTED_GENDER] = gender
        }
    }

    // Step 3: Read gender
    val genderFlow: Flow<String?> = context.userPreferencesDataStore.data.map { prefs ->
        prefs[SELECTED_GENDER]
    }
}
