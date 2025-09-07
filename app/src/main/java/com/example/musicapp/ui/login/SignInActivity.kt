package com.example.musicapp.ui.login


import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AppCompatActivity
import com.example.musicapp.R
import com.example.musicapp.models.UserModel
import com.example.musicapp.ui.home.HomeActivity
import com.example.musicapp.ui.signup.SignUpActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth

class SignInActivity : AppCompatActivity(),LogInContract.view {

    private lateinit var presenter: LoginPresenter
    private lateinit var emaileditText: EditText
    private lateinit var passwordeditText :EditText
    private lateinit var signInButton: Button
    private lateinit var googleSignInButton : Button
    private lateinit var signUpButton: Button
    private lateinit var progressBar:ProgressBar
    private lateinit var model: LoginModel
    lateinit var activityResultLauncher: ActivityResultLauncher<Intent>
    private lateinit var googleSignInClient: GoogleSignInClient
    private lateinit var firebaseAuth: FirebaseAuth
    private val RC_SIGN_IN = 9001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)


       Anhxa()
        // Firebase Auth instance
        firebaseAuth = FirebaseAuth.getInstance()

        // Google Sign-In setup
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))  // Web Client ID from strings.xml
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        // Google Sign-In Button click event
        val signInButton: Button = findViewById(R.id.buttonGoogleSignIn)
        googleSignInButton.setOnClickListener {
            presenter.onGoogleSignInClicked()
        }

        Action()
        signUpButton.setOnClickListener(View.OnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
            finish()

        })







    }
    fun Action(){
        signInButton.setOnClickListener {

            val email = emaileditText.text.toString().trim()
            val password = passwordeditText.text.toString().trim()
            if (email.isNotEmpty() && password.isNotEmpty()) {

                presenter.onSignInClicked(email, password)

            } else {

                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            }}
        googleSignInButton.setOnClickListener{
                presenter.onGoogleSignInClicked()
            }
    }
    fun Anhxa(){
        emaileditText=findViewById(R.id.editTextEmailSignIn)
        passwordeditText=findViewById(R.id.editTextPasswordSignIn)
        signInButton=findViewById(R.id.buttonSignIn)
        googleSignInButton=findViewById(R.id.buttonGoogleSignIn)
        signUpButton=findViewById(R.id.buttontextSignUp)
        progressBar=findViewById(R.id.progressbarSignIn)
        model = LoginModel()
        presenter=LoginPresenter(this,model)




    }
    override fun showLoading(){
        progressBar.visibility=View.VISIBLE

    }
   override fun hideLoading(){
        progressBar.visibility= View.GONE
    }

    override fun showLoginSuccess(user: UserModel) {
        Toast.makeText(this, "Log In Successfull", Toast.LENGTH_LONG).show()
        onDisableInputs()
        // Thực hiện chuyển màn hình
    }
    override fun showLoginError(error: String) {
        Toast.makeText(this, "Error: $error", Toast.LENGTH_LONG).show()
        onEnableInputs()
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

    override fun showProgressBar() {

    }

    override fun launchGoogleSignIn(intent: Intent) {
        startActivityForResult(intent, RC_SIGN_IN)
    }

    override fun getContext(): Context {
    return this
    }


    fun onDisableInputs() {
        signInButton.isEnabled = false
        googleSignInButton.isEnabled = false
        emaileditText.isEnabled = false
        passwordeditText.isEnabled = false
    }
     fun onEnableInputs(){
        signInButton.isEnabled = true
        googleSignInButton.isEnabled = true
        emaileditText.isEnabled = true
        passwordeditText.isEnabled = true
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        presenter.onActivityResult(requestCode, resultCode, data)
    }











}

