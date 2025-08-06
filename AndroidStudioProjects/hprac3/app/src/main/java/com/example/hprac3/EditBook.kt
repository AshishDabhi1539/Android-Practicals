package com.example.publiclibrary

import android.database.Cursor
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EditBook : AppCompatActivity() {

    private var bookName: String? = null
    private var bookAuthor: String? = null
    private var bookPublisher: String? = null
    private var bookQuantity: String? = null

    private lateinit var bookNameEdit: EditText
    private lateinit var bookAuthorEdit: EditText
    private lateinit var bookPublisherEdit: EditText
    private lateinit var bookQuantityEdit: EditText
    private lateinit var bookIdView: TextView
    private lateinit var dbHelper: DbHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_book)

        bookNameEdit = findViewById(R.id.txtupdatebookname)
        bookAuthorEdit = findViewById(R.id.txtupdatebookauthor)
        bookPublisherEdit = findViewById(R.id.txtupdatepublication)
        bookQuantityEdit = findViewById(R.id.txtupdatequantity)
        bookIdView = findViewById(R.id.txtbookid)
        dbHelper = DbHelper(this)

        val btnUpdate: Button = findViewById(R.id.btnupdate)
        val btnDelete: Button = findViewById(R.id.btndelete)

        intent.extras?.let { extras ->
            bookName = extras.getString("bookName")
        }
        retrieveDataFromDatabase()

        btnUpdate.setOnClickListener { updateBook() }
        btnDelete.setOnClickListener { deleteBook() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun retrieveDataFromDatabase() {
        val cursor: Cursor? = dbHelper.getBookByName(bookName ?: return)
        cursor?.use {
            if (it.moveToFirst()) {
                val bookIdIndex = it.getColumnIndex(DbHelper.getBookDetails("BOOK_ID"))
                val bookAuthorIndex = it.getColumnIndex(DbHelper.getBookDetails("BOOK_AUTHOR"))
                val bookPublisherIndex = it.getColumnIndex(DbHelper.getBookDetails("BOOK_PUBLISHER"))
                val bookQuantityIndex = it.getColumnIndex(DbHelper.getBookDetails("BOOK_QUANTITY"))
                val bookAvailableIndex = it.getColumnIndex(DbHelper.getBookDetails("BOOK_AVAILABLE"))

                bookIdView.text = it.getString(bookIdIndex)
                bookAuthor = it.getString(bookAuthorIndex)
                bookPublisher = it.getString(bookPublisherIndex)
                bookQuantity = it.getString(bookQuantityIndex)

                val isAvailable = it.getInt(bookAvailableIndex) == 1
                findViewById<Switch>(R.id.switchavailability).isChecked = isAvailable
            }
        }

        bookNameEdit.setText(bookName)
        bookAuthorEdit.setText(bookAuthor)
        bookPublisherEdit.setText(bookPublisher)
        bookQuantityEdit.setText(bookQuantity)
    }

    private fun updateBook() {
        val name = bookNameEdit.text.toString().trim()
        val author = bookAuthorEdit.text.toString().trim()
        val publication = bookPublisherEdit.text.toString().trim()
        val quantityStr = bookQuantityEdit.text.toString().trim()
        val isAvailable = findViewById<Switch>(R.id.switchavailability).isChecked

        if (name.isEmpty() || author.isEmpty() || publication.isEmpty() || quantityStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val quantity = quantityStr.toInt()
        val bookIdInt = bookIdView.text.toString().toInt()

        try {
            dbHelper.updateBook(bookIdInt, name, author, publication, quantity, isAvailable)
            Toast.makeText(this, "Book updated successfully!", Toast.LENGTH_SHORT).show()
            clearFields()
        } catch (e: Exception) {
            Log.e("UpdateBookActivity", "Error occurred while updating book", e)
            Toast.makeText(this, "Error updating book", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteBook() {
        val bookIdInt = bookIdView.text.toString().toInt()

        try {
            dbHelper.deleteBook(bookIdInt)
            Toast.makeText(this, "Book deleted successfully!", Toast.LENGTH_SHORT).show()
            clearFields()
            finish()
        } catch (e: Exception) {
            Log.e("EditBookActivity", "Error occurred while deleting book", e)
            Toast.makeText(this, "Error deleting book", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearFields() {
        bookNameEdit.setText("")
        bookAuthorEdit.setText("")
        bookPublisherEdit.setText("")
        bookQuantityEdit.setText("")
        findViewById<Switch>(R.id.switchavailability).isChecked = false
    }
}