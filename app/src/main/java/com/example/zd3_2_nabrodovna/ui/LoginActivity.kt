package com.example.zd3_2_nabrodovna.ui

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd3_2_nabrodovna.R
import com.google.android.material.button.MaterialButton

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val loginButton = findViewById<MaterialButton>(R.id.loginButton)

        loginButton.requestFocus()
        loginButton.setOnClickListener {
            if (emailInput.text.isNullOrBlank() || passwordInput.text.isNullOrBlank()) {
                Toast.makeText(this, R.string.empty_fields_error, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            startActivity(Intent(this, ChannelsActivity::class.java))
            finish()
        }
    }
}
