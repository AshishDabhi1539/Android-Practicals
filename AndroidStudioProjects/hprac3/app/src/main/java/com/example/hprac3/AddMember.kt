package com.example.publiclibrary

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.EdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddMember : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        EdgeToEdge.enable(this)
        setContentView(R.layout.activity_add_member)

        val memberName = findViewById<EditText>(R.id.txtmname)
        val memberEmail = findViewById<EditText>(R.id.txtmemail)
        val memberPhone = findViewById<EditText>(R.id.txtmphone)
        val memberAddress = findViewById<EditText>(R.id.txtmaddress)
        val addMember = findViewById<Button>(R.id.btnaddmember)

        // Add member button click listener
        addMember.setOnClickListener {
            val name = memberName.text.toString().trim()
            val email = memberEmail.text.toString().trim()
            val phone = memberPhone.text.toString().trim()
            val address = memberAddress.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                DbHelper(this).use { dbHelper ->
                    dbHelper.addMember(name, email, phone, address)
                    Toast.makeText(this, "Member added successfully", Toast.LENGTH_SHORT).show()
                    memberName.setText("")
                    memberEmail.setText("")
                    memberPhone.setText("")
                    memberAddress.setText("")
                }
            } catch (e: Exception) {
                Log.e("AddMember", "Error adding member", e)
                Toast.makeText(this, "Error adding member", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
