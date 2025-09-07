package com.example.musicapp.ui.signup

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.musicapp.R
import com.example.musicapp.models.UserModel
import com.example.musicapp.ui.home.HomeActivity
import com.example.musicapp.utils.SharedPrefManager
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

class SignUpActivity : AppCompatActivity(), SignUpContract.View {

    private lateinit var presenter: SignUpPresenter
    private lateinit var googleSignInClient: GoogleSignInClient

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var signUpButton: Button
    private lateinit var googleSignUpButton: Button
    private lateinit var progressBar: ProgressBar

    private val RC_SIGN_UP = 1001

    private lateinit var sharedPrefManager: SharedPrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sharedPrefManager = SharedPrefManager(this)
        setContentView(R.layout.activity_sign_up)

        initializeViews()
        setupGoogleSignIn()
        setupListeners()
        val supabase = createSupabaseClient(
            supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
        ) {
            install(Auth)
            install(Postgrest)
            //install other modules
        }


        presenter = SignUpPresenter(this, SignUpModel(),supabase)
    }

    private fun initializeViews() {
        emailEditText = findViewById(R.id.editTextEmailSignUp)
        passwordEditText = findViewById(R.id.editTextPasswordSignUp)
        signUpButton = findViewById(R.id.buttonSignUp)
        googleSignUpButton = findViewById(R.id.buttonGoogleSignIn)
        progressBar = findViewById(R.id.progressbarSignUp)
    }

    private fun setupGoogleSignIn() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)
    }

    private fun setupListeners() {
        signUpButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                presenter.signUpWithEmail(email, password)
            } else {
                Toast.makeText(this, "Vui lòng nhập email và mật khẩu", Toast.LENGTH_SHORT).show()
            }
        }

        googleSignUpButton.setOnClickListener {
            val signInIntent = googleSignInClient.signInIntent
            startActivityForResult(signInIntent, RC_SIGN_UP)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == RC_SIGN_UP) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.getResult(ApiException::class.java)
                val idToken = account?.idToken
                if (idToken != null) {
                    presenter.signUpWithGoogle(idToken)
                } else {
                    showSignUpError("Không lấy được idToken từ Google")
                }
            } catch (e: Exception) {
                showSignUpError("Google Sign-In thất bại")
            }
        }
    }

    override fun showLoading() {
        progressBar.visibility = View.VISIBLE
    }

    override fun hideLoading() {
        progressBar.visibility = View.GONE
    }

    override fun showSignUpSuccess(user: UserModel?) {
        Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_LONG).show()
        // Chuyển sang màn hình khác hoặc hoàn thành đăng ký
        finish()
    }

    override fun showSignUpError(error: String) {
        Toast.makeText(this, error, Toast.LENGTH_LONG).show()
    }

    override fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun hideProgressBar() {
       
    }

    override fun showErrorMessage(errorMessage: String) {

    }

    override fun getContext(): Context {
        return this
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}