package com.example.musicapp.ui.signup

import android.content.Context
import com.example.musicapp.models.UserModel

interface SignUpContract {
    interface View {
        fun showLoading()
        fun hideLoading()
        fun showSignUpSuccess(user: UserModel?)
        fun showSignUpError(error: String)
        fun navigateToHome()
        fun hideProgressBar()
        abstract fun showErrorMessage(errorMessage: String)
        fun getContext(): Context
    }

    interface Presenter {
        fun signUpWithEmail(email: String, password: String)
        fun signUpWithGoogle(idToken: String)
        fun onDestroy()
    }
}