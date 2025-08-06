package com.example.publiclibrary

import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ViewReservedBook : AppCompatActivity() {

    private lateinit var adapter: ReservedBookAdapter
    private val cardItemList = mutableListOf<ReservedCardItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_reserved_book)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewReservedBook)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        adapter = ReservedBookAdapter(this, cardItemList)
        recyclerView.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        refreshAdapters()
    }

    private fun refreshAdapters() {
        cardItemList.clear()
        val dbHelper = DbHelper(this)
        dbHelper.getAllReservedBooks()?.use { cursor ->
            if (cursor.moveToFirst()) {
                val bookNameIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_NAME"))
                val bookAuthorIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_AUTHOR"))
                val bookPublisherIndex = cursor.getColumnIndex(DbHelper.getBookDetails("BOOK_PUBLISHER"))
                val reservedByIndex = cursor.getColumnIndex(DbHelper.getReservedBookDetails("RESERVE_MEMBER_NAME"))

                do {
                    val bookName = cursor.getString(bookNameIndex)
                    val bookAuthor = cursor.getString(bookAuthorIndex)
                    val bookPublisher = cursor.getString(bookPublisherIndex)
                    val reservedBy = cursor.getString(reservedByIndex)

                    cardItemList.add(ReservedCardItem(bookName, bookAuthor, bookPublisher, reservedBy))
                } while (cursor.moveToNext())
            }
        }
        dbHelper.close()
        adapter.notifyDataSetChanged()
    }

    data class ReservedCardItem(
        val name: String,
        val author: String,
        val publisher: String,
        val reservedBy: String
    )

    class ReservedBookAdapter(
        private val context: Context,
        private val cardItems: List<ReservedCardItem>
    ) : RecyclerView.Adapter<ReservedBookAdapter.ViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.reserved_book_item, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val cardItem = cardItems[position]
            holder.viewReservedBookName.text = cardItem.name
            holder.viewReservedBookAuthor.text = cardItem.author
            holder.viewReservedBookPublisher.text = cardItem.publisher
            holder.viewReservedBy.text = cardItem.reservedBy

            holder.itemView.setOnClickListener {
                // Open BookDetailsActivity and pass book details
                val intent = Intent(context, BookDetailsActivity::class.java).apply {
                    putExtra("bookName", cardItem.name)
                    putExtra("bookAuthor", cardItem.author)
                    putExtra("bookPublisher", cardItem.publisher)
                    putExtra("member", cardItem.reservedBy)
                }
                context.startActivity(intent)
            }
        }

        override fun getItemCount(): Int = cardItems.size

        class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val viewReservedBookName: TextView = itemView.findViewById(R.id.txtReservedBookName)
            val viewReservedBookAuthor: TextView = itemView.findViewById(R.id.txtReservedBookAuthor)
            val viewReservedBookPublisher: TextView = itemView.findViewById(R.id.txtReservedBookPublisher)
            val viewReservedBy: TextView = itemView.findViewById(R.id.txtReservedBy)
        }
    }
}