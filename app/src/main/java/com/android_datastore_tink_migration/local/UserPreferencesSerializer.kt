package com.android_datastore_tink_migration.local

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import com.encryptedsharedprefrencesdemo.data.local.UserPreferences
import com.google.protobuf.InvalidProtocolBufferException
import timber.log.Timber
import java.io.InputStream
import java.io.OutputStream
import javax.inject.Inject

class UserPreferencesSerializer @Inject constructor(
    private val cryptoManager: CryptoManager
) : Serializer<UserPreferences> {

    override val defaultValue: UserPreferences = UserPreferences.getDefaultInstance()

    override suspend fun readFrom(input: InputStream): UserPreferences {
        return try {
            // Decrypt the stream before parsing
            Timber.tag("DataStore").d("Reading from DataStore (Decrypting...)")
            val decryptedInput = cryptoManager.decrypt(input)
            UserPreferences.parseFrom(decryptedInput)
        } catch (exception: InvalidProtocolBufferException) {
            throw CorruptionException("Cannot read proto.", exception)
        }
    }

    override suspend fun writeTo(t: UserPreferences, output: OutputStream) {
        // Encrypt the stream while writing
        Timber.tag("DataStore").d("Writing to DataStore (Encrypting...)")
        val encryptedOutput = cryptoManager.encrypt(output)
        t.writeTo(encryptedOutput)
        encryptedOutput.close() // Important to close the stream to finalize encryption
    }
}
