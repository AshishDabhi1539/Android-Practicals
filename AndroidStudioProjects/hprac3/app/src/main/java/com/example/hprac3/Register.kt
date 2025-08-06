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

class Register : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        // Declare EditTexts and Button
        val name = findViewById<EditText>(R.id.txtname)
        val email = findViewById<EditText>(R.id.txtemail)
        val password = findViewById<EditText>(R.id.txtpassword)
        val confirmPassword = findViewById<EditText>(R.id.txtcomfirmpassword)
        val registerButton = findViewById<Button>(R.id.btnregister)

        registerButton.setOnClickListener {
            // Get the text entered by the user in the EditTexts
            val nameText = name.text.toString()
            val emailText = email.text.toString()
            val passwordText = password.text.toString()
            val confirmPasswordText = confirmPassword.text.toString()

            // Check if all fields are not empty
            when {
                nameText.isEmpty() && emailText.isEmpty() && passwordText.isEmpty() && confirmPasswordText.isEmpty() -> {
                    Toast.makeText(this, "Please enter all the data...", Toast.LENGTH_SHORT).show()
                }
                passwordText != confirmPasswordText -> {
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    try {
                        DbHelper(this).use { dbHelper ->
                            // Pass data to db helper
                            dbHelper.registerUser(nameText, emailText, passwordText, confirmPasswordText)
                            Toast.makeText(this, "Register successful!.", Toast.LENGTH_SHORT).show()
                            val intent = Intent(this, Login::class.java)
                            startActivity(intent)
                        }
                    } catch (e: Exception) {
                        Log.e("RegisterActivity", "DB Error occurred", e)
                    }
                }
            }
        }

        val login = findViewById<TextView>(R.id.btnswaplogin)
        login.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}