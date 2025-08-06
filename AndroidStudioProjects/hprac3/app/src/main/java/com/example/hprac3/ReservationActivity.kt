package com.example.publiclibrary

import android.database.Cursor
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ReservationActivity : AppCompatActivity() {

    private lateinit var searchBookAutoComplete: AutoCompleteTextView
    private lateinit var bookDetailsTextView: TextView
    private lateinit var memberSpinner: Spinner
    private lateinit var reserveButton: Button

    private lateinit var dbHelper: DbHelper
    private lateinit var memberAdapter: ArrayAdapter<String>
    private lateinit var bookAdapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reservation)

        searchBookAutoComplete = findViewById(R.id.searchBookAutoComplete)
        bookDetailsTextView = findViewById(R.id.bookDetailsTextView)
        memberSpinner = findViewById(R.id.memberSpinner)
        reserveButton = findViewById(R.id.reserveButton)

        dbHelper = DbHelper(this)

        // Load member names into spinner
        loadMemberNames()

        // Set up reserve button click listener
        reserveButton.setOnClickListener { reserveBook() }

        // Set up AutoCompleteTextView for book search
        setupBookAutoComplete()
    }

    private fun setupBookAutoComplete() {
        val bookNames = ArrayList<String>()
        bookAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, bookNames)
        searchBookAutoComplete.setAdapter(bookAdapter)
        searchBookAutoComplete.threshold = 1 // Show suggestions after typing one character

        // Set item click listener for book suggestions
        searchBookAutoComplete.setOnItemClickListener { parent, _, position, _ ->
            val selectedBook = parent.getItemAtPosition(position) as String
            searchBook(selectedBook)
        }

        // Set text change listener to fetch suggestions dynamically
        searchBookAutoComplete.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                s?.toString()?.let { fetchBookSuggestions(it) }
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun fetchBookSuggestions(query: String) {
        val suggestions = dbHelper.getBookSuggestions(query)
        bookAdapter.clear()
        bookAdapter.addAll(suggestions)
        bookAdapter.notifyDataSetChanged()
    }

    private fun searchBook(bookName: String) {
        dbHelper.getBookByName(bookName)?.use { bookCursor ->
            if (bookCursor.moveToFirst()) {
                // Book found, update book details display
                displayBookDetails(bookCursor)
            } else {
                // Book not found, show error message
                bookDetailsTextView.text = ""
                Toast.makeText(this, "Book not found!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadMemberNames() {
        val memberNames = ArrayList<String>()
        dbHelper.getAllMembers()?.use { cursor ->
            val memberNameColumnIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_NAME"))
            if (memberNameColumnIndex != -1 && cursor.moveToFirst()) {
                do {
                    val memberName = cursor.getString(memberNameColumnIndex)
                    memberNames.add(memberName)
                } while (cursor.moveToNext())
            }
        }
        memberAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, memberNames)
        memberAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        memberSpinner.adapter = memberAdapter
    }

    private fun displayBookDetails(bookCursor: Cursor) {
        val bookIdColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_ID"))
        val authorColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_AUTHOR"))
        val publisherColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_PUBLISHER"))
        val quantityColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_QUANTITY"))

        // Check if column indexes are valid
        if (bookIdColumnIndex != -1 && authorColumnIndex != -1 && publisherColumnIndex != -1 && quantityColumnIndex != -1) {
            val bookId = bookCursor.getInt(bookIdColumnIndex)
            val bookName = searchBookAutoComplete.text.toString().trim()
            val author = bookCursor.getString(authorColumnIndex)
            val publisher = bookCursor.getString(publisherColumnIndex)
            val quantity = bookCursor.getInt(quantityColumnIndex)

            val bookDetails = """
                Book Name: $bookName
                
                
                Author: $author
                
                
                Publisher: $publisher
                
                
                Quantity: $quantity
            """.trimIndent()

            // Update book details display
            bookDetailsTextView.text = bookDetails
        } else {
            // One or more column indexes are invalid
            Toast.makeText(this, "Error retrieving book details", Toast.LENGTH_SHORT).show()
        }
    }

    private fun reserveBook() {
        val bookName = searchBookAutoComplete.text.toString().trim()
        val selectedMemberName = memberSpinner.selectedItem.toString()

        // Get book details
        dbHelper.getBookByName(bookName)?.use { bookCursor ->
            if (bookCursor.moveToFirst()) {
                val bookIdColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_ID"))
                val authorColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_AUTHOR"))
                val publisherColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_PUBLISHER"))
                val quantityColumnIndex = bookCursor.getColumnIndex(DbHelper.getBookDetails("BOOK_QUANTITY"))

                // Check if column indexes are valid
                if (bookIdColumnIndex != -1 && authorColumnIndex != -1 && publisherColumnIndex != -1 && quantityColumnIndex != -1) {
                    val bookId = bookCursor.getInt(bookIdColumnIndex)
                    val author = bookCursor.getString(authorColumnIndex)
                    val publisher = bookCursor.getString(publisherColumnIndex)
                    val quantity = bookCursor.getInt(quantityColumnIndex)

                    val bookDetails = """
                        Book Name: $bookName
                        Author: $author
                        Publisher: $publisher
                        Quantity: $quantity
                    """.trimIndent()

                    // Reserve the book
                    dbHelper.reserveBook(bookId, selectedMemberName)

                    // Update book details display
                    bookDetailsTextView.text = bookDetails

                    // Show success message
                    Toast.makeText(this, "Book reserved successfully!", Toast.LENGTH_SHORT).show()
                } else {
                    // One or more column indexes are invalid
                    Toast.makeText(this, "Error retrieving book details", Toast.LENGTH_SHORT).show()
                }
            } else {
                // Book not found
                Toast.makeText(this, "Book not found!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroy() {
        dbHelper.close()
        super.onDestroy()
    }
}