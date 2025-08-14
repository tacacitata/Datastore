package edu.project.loginlogoutprojects

import android.content.Context
import android.provider.ContactsContract.CommonDataKinds.Email
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_preferences")

class DataStoreManager (private val context: Context) {
    private object PreferencesKeys {
        val NAMA = stringPreferencesKey("nama")
        val NO_HP = stringPreferencesKey("no_hp")
        val EMAIL = stringPreferencesKey("email")
    }

    suspend fun saveUserData(nama: String, no_hp: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[PreferencesKeys.NAMA] = nama
            prefs[PreferencesKeys.NO_HP] = no_hp
            prefs[PreferencesKeys.EMAIL] = email
        }
    }

    suspend fun clearUserData() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }

    val userDataFlow: Flow<UserData?> = context.dataStore.data.map { prefs ->
        val nama = prefs[PreferencesKeys.NAMA]
        val noHp = prefs[PreferencesKeys.NO_HP]
        val email = prefs[PreferencesKeys.EMAIL]

        if (nama!=null && email!=null && noHp!=null) {
            UserData(nama, email, noHp)
        } else {
            null
        }
    }
}