package com.android_datastore_tink_migration.di

import android.content.Context
import com.android_datastore_tink_migration.local.CryptoManager
import com.android_datastore_tink_migration.local.DataStoreRepository
import com.android_datastore_tink_migration.local.Preference
import com.android_datastore_tink_migration.local.PreferenceManager
import com.encryptedsharedprefrencesdemo.data.local.EncPref
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class AppModule {

    /**
     * Provides an instance of [EncPref] for encrypted shared preferences.
     *
     * @param context The application context.
     * @return An instance of [EncPref].
     */
    @Singleton
    @Provides
    fun provideEncryptedSharedPreferences(@ApplicationContext context: Context): EncPref {
        return EncPref(context)
    }

    @Singleton
    @Provides
    fun provideCryptoManager(@ApplicationContext context: Context): CryptoManager {
        return CryptoManager(context)
    }

    @Singleton
    @Provides
    fun provideDataStoreRepository(
        @ApplicationContext context: Context,
        cryptoManager: CryptoManager
    ): DataStoreRepository {
        return DataStoreRepository(context, cryptoManager)
    }

    /**
     * Provides an instance of [Preference] and the application context.
     *
     * @param context The application context.
     * @return An instance of [Preference].
     */
    @Singleton
    @Provides
    fun provideAppPreference(dataStoreRepository: DataStoreRepository): Preference {
        return PreferenceManager(dataStoreRepository)
    }
}