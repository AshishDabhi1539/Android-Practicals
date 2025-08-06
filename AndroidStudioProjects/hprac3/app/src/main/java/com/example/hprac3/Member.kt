package com.example.publiclibrary

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Member : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_member)

        val addMember = findViewById<Button>(R.id.btnaddmemberformdetailsscreen)
        addMember.setOnClickListener {
            val intent = Intent(this, AddMember::class.java)
            startActivity(intent)
        }

        val viewMember = findViewById<Button>(R.id.btnviewmemberfromdetailsscreen)
        viewMember.setOnClickListener {
            val intent = Intent(this, ViewMember::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}