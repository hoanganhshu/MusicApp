package com.example.musicapp.ui.login

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.musicapp.models.UserModel

interface LogInContract {
    interface view{
        fun showLoading()
        fun hideLoading()
        fun showLoginSuccess(user : UserModel)
        fun showLoginError(error : String)
        fun navigateToHome()
        fun hideProgressBar()
        abstract fun showErrorMessage(errorMessage: String)
        fun showProgressBar()
        fun launchGoogleSignIn(intent: Intent)
        fun getContext(): Context

    }
    interface presenter{
        fun loginWithEmail(email : String,password : String)
        fun loginWithGoogle(activity: AppCompatActivity)

    }

}