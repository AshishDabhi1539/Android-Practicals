package com.example.publiclibrary

import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ViewBook : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BookAdapter
    private val cardItemList = mutableListOf<CardItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_book)

        recyclerView = findViewById(R.id.recyclerViewviewbook)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        adapter = BookAdapter(this, cardItemList)
        recyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onResume() {
        super.onResume()
        refreshAdapters()
    }

    private fun refreshAdapters() {
        cardItemList.clear()
        val dbHelper = DbHelper(this)
        dbHelper.getAllBook()?.use { cursor ->
            if (cursor.moveToFirst()) {
                val bookNameIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_NAME"))
                val bookAuthorIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_AUTHOR"))
                val bookPublisherIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_PUBLISHER"))
                val bookQuantityIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_QUANTITY"))
                val bookAvailableIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_AVAILABLE"))

                do {
                    val bookName = cursor.getString(bookNameIndex)
                    val bookAuthor = cursor.getString(bookAuthorIndex)
                    val bookPublisher = cursor.getString(bookPublisherIndex)
                    val bookQuantity = cursor.getString(bookQuantityIndex)
                    val bookAvailable = cursor.getInt(bookAvailableIndex) == 1

                    cardItemList.add(CardItem(bookName, bookAuthor, bookPublisher, bookQuantity, bookAvailable))
                } while (cursor.moveToNext())
            }
        }
        dbHelper.close()
        adapter.notifyDataSetChanged()
    }

    data class CardItem(
        val name: String,
        val author: String,
        val publisher: String,
        val quantity: String,
        val available: Boolean
    )

    class BookAdapter(
        private val context: Context,
        private val cardItems: List<CardItem>
    ) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.allbook, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val cardItem = cardItems[position]
            holder.viewBookName.text = cardItem.name
            holder.viewBookAuthor.text = cardItem.author
            holder.viewBookPublisher.text = cardItem.publisher
            holder.viewBookQuantity.text = cardItem.quantity
            // Set availability
            holder.viewBookAvailable.text = if (cardItem.available) "Available" else "Not Available"

            holder.itemView.setOnClickListener {
                val intent = Intent(context, EditBook::class.java).apply {
                    putExtra("bookName", cardItem.name)
                }
                context.startActivity(intent)
            }
        }

        override fun getItemCount(): Int = cardItems.size

        class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val viewBookName: TextView = itemView.findViewById(R.id.txtallbookcardtitle)
            val viewBookAuthor: TextView = itemView.findViewById(R.id.txtallbookcardauthor)
            val viewBookPublisher: TextView = itemView.findViewById(R.id.txtallbookcardpublisher)
            val viewBookQuantity: TextView = itemView.findViewById(R.id.txtallbookcardquantity)
            val viewBookAvailable: TextView = itemView.findViewById(R.id.txtcardavailable)
        }
    }
}