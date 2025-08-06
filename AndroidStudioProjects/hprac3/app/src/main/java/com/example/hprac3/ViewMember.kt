package com.example.publiclibrary

import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ViewMember : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MemberAdapter
    private val cardItemList = mutableListOf<CardItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_member)

        recyclerView = findViewById(R.id.recyclerViewviewmember)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        adapter = MemberAdapter(this, cardItemList)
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
        dbHelper.getAllMembers()?.use { cursor ->
            if (cursor.moveToFirst()) {
                val memberNameIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_NAME"))
                val memberEmailIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_EMAIL"))
                val memberPhoneIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_PHONE"))
                val memberAddressIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_ADDRESS"))

                do {
                    val memberName = cursor.getString(memberNameIndex)
                    val memberEmail = cursor.getString(memberEmailIndex)
                    val memberPhone = cursor.getString(memberPhoneIndex)
                    val memberAddress = cursor.getString(memberAddressIndex)

                    cardItemList.add(CardItem(memberName, memberEmail, memberPhone, memberAddress))
                } while (cursor.moveToNext())
            } else {
                Toast.makeText(this, "No members found", Toast.LENGTH_SHORT).show()
            }
        }
        dbHelper.close()
        adapter.notifyDataSetChanged()
    }

    data class CardItem(
        val name: String,
        val email: String,
        val phone: String,
        val address: String
    )

    class MemberAdapter(
        private val context: Context,
        private val cardItems: List<CardItem>
    ) : RecyclerView.Adapter<MemberAdapter.ViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.allmember, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val cardItem = cardItems[position]
            holder.txtMemberName.text = cardItem.name
            holder.txtMemberEmail.text = cardItem.email
            holder.txtMemberPhone.text = cardItem.phone
            holder.txtMemberAddress.text = cardItem.address

            holder.itemView.setOnClickListener {
                val intent = Intent(context, EditMember::class.java).apply {
                    putExtra("memberName", cardItem.name)
                }
                context.startActivity(intent)
            }
        }

        override fun getItemCount(): Int = cardItems.size

        class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val txtMemberName: TextView = itemView.findViewById(R.id.txt_member_name)
            val txtMemberEmail: TextView = itemView.findViewById(R.id.txt_member_email)
            val txtMemberPhone: TextView = itemView.findViewById(R.id.txt_member_phone)
            val txtMemberAddress: TextView = itemView.findViewById(R.id.txt_member_address)
        }
    }
}