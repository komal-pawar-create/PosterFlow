package com.example.auth

import android.content.Context
import androidx.core.content.edit
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class AuthSessionStore(context: Context) {
    private val prefs = context.getSharedPreferences("auth_session", Context.MODE_PRIVATE)
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
    private val userAdapter = moshi.adapter(AuthUser::class.java)
    private val profileAdapter = moshi.adapter(UserProfile::class.java)

    fun save(user: AuthUser, profile: UserProfile?) {
        prefs.edit {
            putString(KEY_USER, userAdapter.toJson(user))
            if (profile != null) putString(KEY_PROFILE, profileAdapter.toJson(profile))
            putBoolean(KEY_AUTHENTICATED, true)
        }
    }

    fun saveProfile(profile: UserProfile) {
        prefs.edit {
            putString(KEY_PROFILE, profileAdapter.toJson(profile))
        }
    }

    fun restoreUser(): AuthUser? {
        if (!prefs.getBoolean(KEY_AUTHENTICATED, false)) return null
        return prefs.getString(KEY_USER, null)?.let { userAdapter.fromJson(it) }
    }

    fun restoreProfile(): UserProfile? {
        return prefs.getString(KEY_PROFILE, null)?.let { profileAdapter.fromJson(it) }
    }

    fun clear() {
        prefs.edit { clear() }
    }

    private companion object {
        const val KEY_USER = "user"
        const val KEY_PROFILE = "profile"
        const val KEY_AUTHENTICATED = "authenticated"
    }
}
