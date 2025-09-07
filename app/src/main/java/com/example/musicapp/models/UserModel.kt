package com.example.musicapp.models


import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson

data class UserModel(
    var id: String = "",
    var email: String = "",
    var username: String = "",
    var passworduser: String = "",
    var displayname: String = ""
) {
    companion object {
        private const val PREF_NAME = "user_prefs"
        private const val KEY_USER = "key_user"
        private val gson = Gson()

        fun save(context: Context, user: UserModel) {
            val prefs: SharedPreferences =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            prefs.edit().putString(KEY_USER, gson.toJson(user)).apply()
        }

        fun get(context: Context): UserModel? {
            val prefs: SharedPreferences =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            val json = prefs.getString(KEY_USER, null) ?: return null
            return gson.fromJson(json, UserModel::class.java)
        }

        fun clear(context: Context) {
            val prefs: SharedPreferences =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            prefs.edit().remove(KEY_USER).apply()
        }
    }
}
