package com.android_datastore_tink_migration.local

import android.content.Context
import com.google.crypto.tink.KeyTemplates
import com.google.crypto.tink.StreamingAead
import com.google.crypto.tink.integration.android.AndroidKeysetManager
import java.io.InputStream
import java.io.OutputStream

class CryptoManager(context: Context) {

    private val aead = AndroidKeysetManager.Builder()
        .withSharedPref(context, "streaming_keyset", "streaming_key_preference")
        .withKeyTemplate(KeyTemplates.get("AES128_GCM_HKDF_4KB"))
        .withMasterKeyUri("android-keystore://master_key")
        .build()
        .keysetHandle
        .getPrimitive(StreamingAead::class.java)

    fun encrypt(outputStream: OutputStream): OutputStream {
        return aead.newEncryptingStream(outputStream, ByteArray(0))
    }

    fun decrypt(inputStream: InputStream): InputStream {
        return aead.newDecryptingStream(inputStream, ByteArray(0))
    }
}
