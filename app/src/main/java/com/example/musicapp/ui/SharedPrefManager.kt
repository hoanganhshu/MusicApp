package com.example.musicapp.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.musicapp.models.UserModel
import com.google.gson.Gson

class SharedPrefManager(context: Context) {

    private val PREF_NAME = "user_prefs"
    private val KEY_USER = "key_user"

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = sharedPreferences.edit()
    private val gson = Gson()


    fun saveUser(user: UserModel) {
        val json = gson.toJson(user)
        editor.putString(KEY_USER, json)
        editor.apply()
    }


    fun getUser(): UserModel? {
        val json = sharedPreferences.getString(KEY_USER, null)
        return if (json != null) gson.fromJson(json, UserModel::class.java) else null
    }


    fun clearUser() {
        editor.remove(KEY_USER)
        editor.apply()
    }


    fun isLoggedIn(): Boolean {
        return getUser() != null
    }
}
