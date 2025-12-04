# Encrypted DataStore Sample App (Migration Demo)

This sample app demonstrates how to **migrate** from the deprecated `EncryptedSharedPreferences` to the modern **Proto DataStore** secured by **Google Tink**.

## 🚀 Overview

As of 2025, `EncryptedSharedPreferences` is deprecated. This project serves as a reference implementation for migrating your secure storage to a robust, future-proof architecture using:

*   **Jetpack DataStore (Proto):** Type-safe, asynchronous, and main-thread safe storage.
*   **Google Tink (StreamingAead):** Industry-standard encryption that encrypts the data stream on-the-fly.

## ✨ Features

*   **🔐 Secure Storage:** Uses AES-128 GCM HKDF 4KB streaming encryption via Google Tink.
*   **📦 Type Safety:** Uses Protocol Buffers (`user_prefs.proto`) to define the data schema.
*   **🔄 Seamless Migration:** Includes a `SharedPreferencesMigration` strategy to automatically move data from old `SharedPreferences` (or `EncryptedSharedPreferences`) to DataStore upon first launch.
*   **⚡ Modern Android:** Built with Kotlin, Coroutines, Flow, and Hilt.

## 🛠️ Architecture

### The Old Way (Deprecated)
*   **EncryptedSharedPreferences:** Wrapped `SharedPreferences` with an encryption layer.
*   **Issues:** Synchronous I/O on main thread, strict mode violations, and stability issues on some devices.

### The New Way (Implemented Here)
1.  **CryptoManager:** Manages the Tink keyset (stored in Android Keystore) and provides `encrypt`/`decrypt` streams.
2.  **UserPreferencesSerializer:** Intercepts DataStore read/write operations. It decrypts the stream before parsing the Proto object and encrypts it before writing to disk.
3.  **DataStoreRepository:** Exposes a clean API (`Flow<UserPreferences>`) and handles the migration logic.

## 📲 Installation

1.  Clone this repository.
2.  Open in Android Studio (Koala or newer recommended).
3.  Run on an emulator or physical device.

## 🔍 Verification

To verify the encryption:
1.  Run the app and save some data.
2.  Open **Device File Explorer** in Android Studio.
3.  Navigate to `/data/data/com.encryptedsharedprefrencesdemo/files/datastore/user_prefs.pb`.
4.  Try to open the file. You will see unreadable binary data, confirming that Tink is working!

## 📚 Resources

*   [Medium Article: Encrypted Preferences with Google Tink](https://jaypatelbond.medium.com/encrypted-preferences-with-google-tink-navigating-android-data-encryption-c133fb512fde) (Part 1)
*   [Goodbye EncryptedSharedPreferences: A 2026 Migration Guide](https://jaypatelbond.medium.com/4b819b4a537a?source=friends_link&sk=1071bb5b6c3bbd39d74dfecd8af575de) (Part 2)

## 📄 License

This project is licensed under the [MIT License](LICENSE).
