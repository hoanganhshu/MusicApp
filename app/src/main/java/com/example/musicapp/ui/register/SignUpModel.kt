package com.example.musicapp.ui.signup

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

class SignUpModel {

    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()

    // Đăng ký bằng Email và Password
    suspend fun signUpWithEmail(email: String, password: String): AuthResult {
        return firebaseAuth.createUserWithEmailAndPassword(email, password).await()
    }

    // Đăng ký bằng Google
    suspend fun signUpWithGoogle(idToken: String): AuthResult {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        return firebaseAuth.signInWithCredential(credential).await()
    }
}
