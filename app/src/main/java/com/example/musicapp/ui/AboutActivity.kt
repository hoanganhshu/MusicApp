package com.example.musicapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.appbar.MaterialToolbar

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)


        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_about)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.navigationIcon?.setTint(ContextCompat.getColor(this, android.R.color.white))

        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }


        val tvVersion = findViewById<TextView>(R.id.tv_version)
        tvVersion.text = "Phiên bản: 1.0"


        val btnContact = findViewById<Button>(R.id.btn_contact)
        btnContact.setOnClickListener {
            val email = "hoanganh4709@gmail.com"
            val subject = "Yêu cầu hỗ trợ - MusicApp"
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
                putExtra(Intent.EXTRA_SUBJECT, subject)
            }

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(Intent.createChooser(intent, "Gửi email qua"))
            }
        }
    }
}
