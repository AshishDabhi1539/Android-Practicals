package com.example.publiclibrary

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val btnBook = findViewById<Button>(R.id.btnbook)
        btnBook.setOnClickListener {
            startActivity(Intent(this, Book::class.java))
        }

        val member = findViewById<Button>(R.id.btnmember)
        member.setOnClickListener {
            startActivity(Intent(this, Member::class.java))
        }

        val lend = findViewById<Button>(R.id.btnlendbook)
        lend.setOnClickListener {
            startActivity(Intent(this, ReservationActivity::class.java))
        }

        val returnBook = findViewById<Button>(R.id.btnreturn)
        returnBook.setOnClickListener {
            startActivity(Intent(this, ViewReservedBook::class.java))
        }

        val home = findViewById<Button>(R.id.btnhome)
        home.setOnClickListener {
            // refresh the activity
            startActivity(intent)
        }

        val store = findViewById<Button>(R.id.btnstore)
        store.setOnClickListener {
            startActivity(Intent(this, ViewBook::class.java))
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}