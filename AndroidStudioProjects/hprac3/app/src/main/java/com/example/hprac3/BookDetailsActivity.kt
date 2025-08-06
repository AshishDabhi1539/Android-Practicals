package com.example.publiclibrary

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookDetailsActivity : AppCompatActivity() {

    private lateinit var bookName: String
    private lateinit var bookAuthor: String
    private lateinit var bookPublisher: String
    private lateinit var member: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_details)

        // Get book details from intent
        val intent: Intent = intent
        bookName = intent.getStringExtra("bookName") ?: ""
        bookAuthor = intent.getStringExtra("bookAuthor") ?: ""
        bookPublisher = intent.getStringExtra("bookPublisher") ?: ""
        member = intent.getStringExtra("member") ?: ""

        // Display book details
        val txtBookName = findViewById<TextView>(R.id.txtBookName)
        val txtBookAuthor = findViewById<TextView>(R.id.txtBookAuthor)
        val txtBookPublisher = findViewById<TextView>(R.id.txtBookPublisher)
        val txtMember = findViewById<TextView>(R.id.txtBookQuantity)

        txtBookName.text = bookName
        txtBookAuthor.text = bookAuthor
        txtBookPublisher.text = bookPublisher
        txtMember.text = member

        // Button for returning the book
        val btnReturnBook = findViewById<Button>(R.id.btnReturnBook)
        btnReturnBook.setOnClickListener {
            returnBook()
        }
    }

    private fun returnBook() {
        try {
            DbHelper(this).use { dbHelper ->
                dbHelper.returnBook(bookName)
                Toast.makeText(this, "Book returned successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
        } catch (e: Exception) {
            Log.e("ReturnActivity", "Error occurred while deleting member", e)
            Toast.makeText(this, "Error returning book", Toast.LENGTH_SHORT).show()
        }
    }
}
