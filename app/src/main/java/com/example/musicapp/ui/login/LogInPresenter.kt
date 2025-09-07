package com.example.musicapp.ui.login

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.musicapp.R
import com.example.musicapp.models.UserModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseUser

class LoginPresenter(
    private val view: LogInContract.view,
    private val model: LoginModel
) {
    companion object {
        private const val RC_SIGN_IN = 9001
    }


    fun onSignInClicked(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            view.showErrorMessage("Please enter both email and password.")
            return
        }

        view.showProgressBar()
        model.signInWithEmail(email, password, object : LoginModel.LoginCallback {
            override fun onSuccess(user: FirebaseUser) {
                val appUser = UserModel(
                    id = user.uid,
                    email = user.email ?: "",
                    username = user.displayName ?: "",
                    displayname = user.displayName ?: ""
                )
                UserModel.save(view.getContext(), appUser)
                view.hideLoading()
                view.navigateToHome()
            }

            override fun onFailure(errorMessage: String) {
                view.hideProgressBar()
                view.showErrorMessage(errorMessage)
            }
        })
    }

    fun onGoogleSignInClicked() {
        view.showProgressBar()

        // Giả sử bạn đã cấu hình Google Sign-In ở đâu đó trong ứng dụng
        val googleSignInClient = GoogleSignIn.getClient(
            view as Context,
            GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(view.getString(R.string.default_web_client_id))
                .requestEmail()
                .build()
        )


        val signInIntent = googleSignInClient.signInIntent
        view.launchGoogleSignIn(signInIntent)
    }

    // Handle Google Sign-In result
    fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == RC_SIGN_IN && resultCode == AppCompatActivity.RESULT_OK) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            handleSignInResult(task)
        }
    }


    private fun handleSignInResult(completedTask: Task<GoogleSignInAccount>) {
        try {
            val account = completedTask.getResult(ApiException::class.java)
            model.signInWithGoogle(account.idToken!!, object : LoginModel.LoginCallback {
                override fun onSuccess(user: FirebaseUser) {
                    val appUser = UserModel(
                        id = user.uid,
                        email = user.email ?: "",
                        username = user.displayName ?: "",
                        displayname = user.displayName ?: ""
                    )
                    UserModel.save(view.getContext(), appUser)
                    view.hideProgressBar()
                    view.navigateToHome()
                }

                override fun onFailure(errorMessage: String) {
                    view.hideProgressBar()
                    view.showErrorMessage(errorMessage)
                }
            })
        } catch (e: ApiException) {
            view.hideProgressBar()
            view.showErrorMessage("Google Sign-In failed")
        }
    }
}
