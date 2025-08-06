package com.example.publiclibrary.com.example.hprac3

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.EdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddBook : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        EdgeToEdge.enable(this)
        setContentView(R.layout.activity_add_book)

        val bookName = findViewById<EditText>(R.id.txtbname)
        val bookAuthor = findViewById<EditText>(R.id.txtbauthor)
        val bookPublication = findViewById<EditText>(R.id.txtbpublication)
        val bookQuantity = findViewById<EditText>(R.id.txtquntity)
        val addBook = findViewById<Button>(R.id.btnadd)

        addBook.setOnClickListener {
            val name = bookName.text.toString().trim()
            val author = bookAuthor.text.toString().trim()
            val publication = bookPublication.text.toString().trim()
            val quantityStr = bookQuantity.text.toString().trim()

            if (name.isEmpty() || author.isEmpty() || publication.isEmpty() || quantityStr.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val quantity = quantityStr.toIntOrNull()
            if (quantity == null) {
                Toast.makeText(this, "Please enter a valid quantity", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val available = quantity > 0

            try {
                DbHelper(this).use { dbHelper ->
                    dbHelper.addBook(name, author, publication, quantity, available)
                    Toast.makeText(this, "Book added successfully", Toast.LENGTH_SHORT).show()
                    bookName.setText("")
                    bookAuthor.setText("")
                    bookPublication.setText("")
                    bookQuantity.setText("")
                }
            } catch (e: Exception) {
                Log.e("AddBook", "Error adding book", e)
                Toast.makeText(this, "Error adding book", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
