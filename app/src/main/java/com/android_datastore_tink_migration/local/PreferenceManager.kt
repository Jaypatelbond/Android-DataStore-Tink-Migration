package com.android_datastore_tink_migration.local

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import timber.log.Timber
import javax.inject.Inject

class PreferenceManager @Inject constructor(
    private val dataStoreRepository: DataStoreRepository
) : Preference {

    override fun setLogin(isLogin: Boolean) {
        runBlocking {
            dataStoreRepository.updateLoginState(isLogin)
        }
    }

    override fun isLogin(): Boolean {
        return runBlocking {
            dataStoreRepository.userPreferencesFlow.first().isLogin
        }
    }

    override fun setUserId(customerId: String) {
        Timber.tag("DataStore").d("PreferenceManager.setUserId called with $customerId")
        runBlocking {
            dataStoreRepository.updateUserId(customerId)
        }
    }

    override fun getUserId(): String {
        return runBlocking {
            dataStoreRepository.userPreferencesFlow.first().userId
        }
    }
}