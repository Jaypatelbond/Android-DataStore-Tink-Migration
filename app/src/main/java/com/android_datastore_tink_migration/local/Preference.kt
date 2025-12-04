package com.android_datastore_tink_migration.local

interface Preference {

    fun setLogin(isLogin: Boolean)

    fun isLogin(): Boolean

    fun setUserId(userId: String)

    fun getUserId(): String


}
