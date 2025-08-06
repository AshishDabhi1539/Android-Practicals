package com.example.publiclibrary

import android.database.Cursor
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EditMember : AppCompatActivity() {

    private lateinit var memberName: String
    private var memberEmail: String? = null
    private var memberPhone: String? = null
    private var memberAddress: String? = null

    private lateinit var memberNameEdit: EditText
    private lateinit var memberEmailEdit: EditText
    private lateinit var memberPhoneEdit: EditText
    private lateinit var memberAddressEdit: EditText
    private lateinit var memberIdView: TextView
    private lateinit var dbHelper: DbHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_member)

        memberNameEdit = findViewById(R.id.txtupdatemembername)
        memberEmailEdit = findViewById(R.id.txtupdatememberemail)
        memberPhoneEdit = findViewById(R.id.txtupdatememberphone)
        memberAddressEdit = findViewById(R.id.txtupdatememberaddress)
        memberIdView = findViewById(R.id.txtmemberid)
        dbHelper = DbHelper(this)

        val btnUpdate = findViewById<Button>(R.id.btnupdatemember)
        val btnDelete = findViewById<Button>(R.id.btndeletemember)

        intent.extras?.let { extras ->
            memberName = extras.getString("memberName") ?: ""
        }
        retrieveDataFromDatabase()

        btnUpdate.setOnClickListener { updateMember() }
        btnDelete.setOnClickListener { deleteMember() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun retrieveDataFromDatabase() {
        dbHelper.getMemberByName(memberName)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val memberIdIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_ID"))
                val memberEmailIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_EMAIL"))
                val memberPhoneIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_PHONE"))
                val memberAddressIndex = cursor.getColumnIndex(DbHelper.getMemberDetails("MEMBER_ADDRESS"))

                memberIdView.text = cursor.getString(memberIdIndex)
                memberEmail = cursor.getString(memberEmailIndex)
                memberPhone = cursor.getString(memberPhoneIndex)
                memberAddress = cursor.getString(memberAddressIndex)
            }
        }

        memberNameEdit.setText(memberName)
        memberEmailEdit.setText(memberEmail)
        memberPhoneEdit.setText(memberPhone)
        memberAddressEdit.setText(memberAddress)
    }

    private fun updateMember() {
        val name = memberNameEdit.text.toString().trim()
        val email = memberEmailEdit.text.toString().trim()
        val phone = memberPhoneEdit.text.toString().trim()
        val address = memberAddressEdit.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val memberIdInt = memberIdView.text.toString().toInt()

        try {
            DbHelper(this).use { db ->
                db.updateMember(memberIdInt, name, email, phone, address)
                Toast.makeText(this, "Member updated successfully!", Toast.LENGTH_SHORT).show()
                clearFields()
            }
        } catch (e: Exception) {
            Log.e("EditMemberActivity", "Error occurred while updating member", e)
            Toast.makeText(this, "Error updating member", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteMember() {
        val memberIdInt = memberIdView.text.toString().toInt()

        try {
            DbHelper(this).use { db ->
                db.deleteMember(memberIdInt)
                Toast.makeText(this, "Member deleted successfully!", Toast.LENGTH_SHORT).show()
                clearFields()
                finish()
            }
        } catch (e: Exception) {
            Log.e("EditMemberActivity", "Error occurred while deleting member", e)
            Toast.makeText(this, "Error deleting member", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearFields() {
        memberNameEdit.setText("")
        memberEmailEdit.setText("")
        memberPhoneEdit.setText("")
        memberAddressEdit.setText("")
    }
}