package com.example.musicapp.ui.login


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider


class LoginModel {

    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()

    interface LoginCallback {
        fun onSuccess(user: FirebaseUser)
        fun onFailure(errorMessage: String)
    }

    // Xử lý đăng nhập với Google
    fun signInWithGoogle(idToken: String, callback: LoginCallback) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = firebaseAuth.currentUser
                    callback.onSuccess(user!!)
                } else {
                    callback.onFailure(task.exception?.message ?: "Google Sign-In failed")
                }
            }
    }

    // Xử lý đăng nhập với email và mật khẩu
    fun signInWithEmail(email: String, password: String, callback: LoginCallback) {
        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = firebaseAuth.currentUser
                    callback.onSuccess(user!!)
                } else {
                    callback.onFailure(task.exception?.message ?: "Email Sign-In failed")
                }
            }
    }


}




