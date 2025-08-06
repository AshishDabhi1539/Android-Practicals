package com.example.publiclibrary

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        // Declare EditTexts and Button
        val email = findViewById<EditText>(R.id.txtloginemail)
        val password = findViewById<EditText>(R.id.txtloginpassword)
        val loginButton = findViewById<Button>(R.id.btnlogin)

        loginButton.setOnClickListener {
            // Get the text entered by the user in the EditTexts
            val emailText = email.text.toString().trim()
            val passwordText = password.text.toString().trim()

            // Check if email and password are not empty
            if (emailText.isNotEmpty() && passwordText.isNotEmpty()) {
                try {
                    DbHelper(this).use { dbHelper ->
                        // Pass email and password to the dbhelper
                        if (dbHelper.loginUser(emailText, passwordText)) {
                            Toast.makeText(this, "Login successful!.", Toast.LENGTH_SHORT).show()
                            val intent = Intent(this, Home::class.java)
                            startActivity(intent)
                            finish()
                        } else {
                            // If login is not successful, show an error message
                            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
                        }
                    }
                } catch (e: Exception) {
                    Log.e("LoginActivity", "DB Error occurred", e)
                }
            }
        }

        val register = findViewById<TextView>(R.id.btnswapregister)
        register.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}