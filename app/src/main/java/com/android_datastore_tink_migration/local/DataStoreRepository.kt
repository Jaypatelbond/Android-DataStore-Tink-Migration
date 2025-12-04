package com.android_datastore_tink_migration.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import androidx.datastore.migrations.SharedPreferencesMigration
import androidx.datastore.migrations.SharedPreferencesView
import com.encryptedsharedprefrencesdemo.data.local.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private const val DATA_STORE_FILE_NAME = "user_prefs.pb"
private const val SHARED_PREFS_NAME = "secret_shared_prefs"

@Singleton
class DataStoreRepository @Inject constructor(
    private val context: Context,
    cryptoManager: CryptoManager
) {

    private val Context.userPreferencesStore: DataStore<UserPreferences> by dataStore(
        fileName = DATA_STORE_FILE_NAME,
        serializer = UserPreferencesSerializer(cryptoManager),
        produceMigrations = { context ->
            listOf(
                SharedPreferencesMigration(
                    context,
                    SHARED_PREFS_NAME
                ) { sharedPrefs: SharedPreferencesView, currentData: UserPreferences ->
                    // Migration logic: Map old SharedPreferences to new Proto object
                    Timber.tag("DataStore").d("Starting migration from SharedPreferences...")
                    val isLogin = sharedPrefs.getBoolean("pref_is_login", false)
                    val userId = sharedPrefs.getString("user_id", "")
                    
                    Timber.tag("DataStore").d("Migrating - isLogin: $isLogin, userId: $userId")

                    currentData.toBuilder()
                        .setIsLogin(isLogin)
                        .setUserId(userId)
                        .build()
                }
            )
        }
    )

    val userPreferencesFlow: Flow<UserPreferences> = context.userPreferencesStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(UserPreferences.getDefaultInstance())
            } else {
                throw exception
            }
        }

    suspend fun updateLoginState(isLogin: Boolean) {
        context.userPreferencesStore.updateData { preferences ->
            preferences.toBuilder().setIsLogin(isLogin).build()
        }
    }

    suspend fun updateUserId(userId: String) {
        context.userPreferencesStore.updateData { preferences ->
            preferences.toBuilder().setUserId(userId).build()
        }
    }
}
