package com.example.t4mobile.utils

import android.content.Context

class PrefManager(context: Context) {

    private val pref = context.getSharedPreferences("DATA_LOGIN", Context.MODE_PRIVATE)
    private val editor = pref.edit()

    fun setLogin(username: String) {
        editor.putString("USERNAME", username)
        editor.putBoolean("STATUS", true)
        editor.apply()
    }

    fun isLogin(): Boolean {
        return pref.getBoolean("STATUS", false)
    }

    fun getUsername(): String? {
        return pref.getString("USERNAME", "")
    }

    fun logout() {
        editor.clear()
        editor.apply()
    }
}