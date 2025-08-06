package com.example.publiclibrary

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.EdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Book : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        EdgeToEdge.enable(this)
        setContentView(R.layout.activity_book)

        val addBook = findViewById<Button>(R.id.btnaddbookformdetailsscreen)
        addBook.setOnClickListener {
            val intent = Intent(this, AddBook::class.java)
            startActivity(intent)
        }

        val viewBook = findViewById<Button>(R.id.btnviewbookfromdetailsscreen)
        viewBook.setOnClickListener {
            val intent = Intent(this, ViewBook::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
