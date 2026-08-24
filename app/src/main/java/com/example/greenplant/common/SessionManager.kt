package com.example.greenplant.common

import android.content.Context

class SessionManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "GreenPlantSession",
        Context.MODE_PRIVATE
    )

    fun saveUser(
        userId: Int,
        name: String,
        email: String
    ) {
        preferences.edit()
            .putInt("user_id", userId)
            .putString("user_name", name)
            .putString("user_email", email)
            .putBoolean("is_logged_in", true)
            .apply()
    }

    fun getUserId(): Int {
        return preferences.getInt("user_id", -1)
    }

    fun getUserName(): String {
        return preferences.getString("user_name", "") ?: ""
    }

    fun getUserEmail(): String {
        return preferences.getString("user_email", "") ?: ""
    }

    fun isLoggedIn(): Boolean {
        return preferences.getBoolean("is_logged_in", false)
    }

    fun clearSession() {
        preferences.edit().clear().apply()
    }
}