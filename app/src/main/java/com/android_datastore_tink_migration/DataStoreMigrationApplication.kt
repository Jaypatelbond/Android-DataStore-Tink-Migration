package com.android_datastore_tink_migration

import android.app.Application
import com.encryptedsharedprefrencesdemo.data.local.EncPref
import com.google.crypto.tink.streamingaead.StreamingAeadConfig
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import java.security.GeneralSecurityException
import javax.inject.Inject

@HiltAndroidApp
class DataStoreMigrationApplication : Application() {

    @Inject
    lateinit var encPref: EncPref

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        try {
            StreamingAeadConfig.register()
        } catch (e: GeneralSecurityException) {
            Timber.e(e, "Failed to register Tink Streaming Aead")
        }
    }

}