package com.example.publiclibrary

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DbHelper(context: Context) : SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    companion object {
        private const val DB_NAME = "LDB"
        private const val DB_VERSION = 1
        private const val USER_TABLE = "user"
        private const val BOOK_TABLE = "book"
        private const val TABLE_MEMBER = "members"
        private const val RESERVE_TABLE = "book_reserve"

        // User table constants
        private const val ID = "id"
        private const val NAME = "name"
        private const val EMAIL = "email"
        private const val PASSWORD = "password"
        private const val CONFIRM_PASSWORD = "confirm_password"

        // Book table constants
        private const val BOOK_ID = "bid"
        private const val BOOK_NAME = "bname"
        private const val BOOK_AUTHOR = "bauthor"
        private const val BOOK_PUBLISHER = "bpublisher"
        private const val BOOK_QUANTITY = "bquantity"
        private const val BOOK_AVAILABLE = "bavailable"

        // Member table constants
        private const val MEMBER_ID = "id"
        private const val MEMBER_NAME = "name"
        private const val MEMBER_EMAIL = "email"
        private const val MEMBER_PHONE = "phone"
        private const val MEMBER_ADDRESS = "address"

        // Reserve table constants
        private const val RESERVE_ID = "reserve_id"
        private const val RESERVE_BOOK_ID = "book_id"
        private const val RESERVE_MEMBER_NAME = "member_name"

        fun getBookDetails(detailType: String): String? = when (detailType) {
            "BOOK_ID" -> BOOK_ID
            "BOOK_NAME" -> BOOK_NAME
            "BOOK_AUTHOR" -> BOOK_AUTHOR
            "BOOK_PUBLISHER" -> BOOK_PUBLISHER
            "BOOK_QUANTITY" -> BOOK_QUANTITY
            "BOOK_AVAILABLE" -> BOOK_AVAILABLE
            else -> null
        }

        fun getMemberDetails(detailType: String): String? = when (detailType) {
            "MEMBER_ID" -> MEMBER_ID
            "MEMBER_NAME" -> MEMBER_NAME
            "MEMBER_EMAIL" -> MEMBER_EMAIL
            "MEMBER_PHONE" -> MEMBER_PHONE
            "MEMBER_ADDRESS" -> MEMBER_ADDRESS
            else -> null
        }

        fun getReservedBookDetails(reservedBy: String): String? = when (reservedBy) {
            "RESERVE_ID" -> RESERVE_ID
            "RESERVE_BOOK_ID" -> RESERVE_BOOK_ID
            "RESERVE_MEMBER_NAME" -> RESERVE_MEMBER_NAME
            else -> null
        }
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createUserTableQuery = """
            CREATE TABLE IF NOT EXISTS $USER_TABLE (
                $ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $NAME TEXT,
                $EMAIL TEXT,
                $PASSWORD TEXT,
                $CONFIRM_PASSWORD TEXT
            )
        """.trimIndent()
        db.execSQL(createUserTableQuery)

        val createBookTableQuery = """
            CREATE TABLE IF NOT EXISTS $BOOK_TABLE (
                $BOOK_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $BOOK_NAME TEXT,
                $BOOK_AUTHOR TEXT,
                $BOOK_PUBLISHER TEXT,
                $BOOK_QUANTITY INTEGER,
                $BOOK_AVAILABLE BOOL
            )
        """.trimIndent()
        db.execSQL(createBookTableQuery)

        val createMemberTableQuery = """
            CREATE TABLE $TABLE_MEMBER (
                $MEMBER_ID INTEGER PRIMARY KEY,
                $MEMBER_NAME TEXT,
                $MEMBER_EMAIL TEXT,
                $MEMBER_PHONE TEXT,
                $MEMBER_ADDRESS TEXT
            )
        """.trimIndent()
        db.execSQL(createMemberTableQuery)

        val createReserveTableQuery = """
            CREATE TABLE IF NOT EXISTS $RESERVE_TABLE (
                $RESERVE_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $RESERVE_BOOK_ID INTEGER,
                $RESERVE_MEMBER_NAME TEXT,
                FOREIGN KEY($RESERVE_BOOK_ID) REFERENCES $BOOK_TABLE($BOOK_ID),
                FOREIGN KEY($RESERVE_MEMBER_NAME) REFERENCES $TABLE_MEMBER($MEMBER_NAME)
            )
        """.trimIndent()
        db.execSQL(createReserveTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $USER_TABLE")
        db.execSQL("DROP TABLE IF EXISTS $BOOK_TABLE")
        onCreate(db)
    }

    fun loginUser(email: String, password: String): Boolean {
        val db = readableDatabase
        var cursor: Cursor? = null
        var isLoggedIn = false

        try {
            val selectQuery = "SELECT * FROM $USER_TABLE WHERE $EMAIL = ? AND $PASSWORD = ?"
            cursor = db.rawQuery(selectQuery, arrayOf(email, password))
            if (cursor?.count ?: 0 > 0) {
                isLoggedIn = true
            }
        } finally {
            cursor?.close()
            db.close()
        }
        return isLoggedIn
    }

    fun registerUser(name: String, email: String, password: String, confirmPassword: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(NAME, name)
            put(EMAIL, email)
            put(PASSWORD, password)
            put(CONFIRM_PASSWORD, confirmPassword)
        }
        db.insert(USER_TABLE, null, values)
        db.close()
    }

    fun addBook(bookName: String, bookAuthor: String, bookPublisher: String, bookQuantity: Int, bookAvailable: Boolean) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(BOOK_NAME, bookName)
            put(BOOK_AUTHOR, bookAuthor)
            put(BOOK_PUBLISHER, bookPublisher)
            put(BOOK_QUANTITY, bookQuantity)
            put(BOOK_AVAILABLE, bookAvailable)
        }

        val result = db.insert(BOOK_TABLE, null, values)
        if (result == -1L) {
            Log.d("DbHelper", "Failed to add book")
        } else {
            Log.d("DbHelper", "Book added successfully")
        }
        db.close()
    }

    fun updateBook(bookId: Int, bookName: String, bookAuthor: String, bookPublisher: String, bookQuantity: Int, bookAvailable: Boolean) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(BOOK_NAME, bookName)
            put(BOOK_AUTHOR, bookAuthor)
            put(BOOK_PUBLISHER, bookPublisher)
            put(BOOK_QUANTITY, bookQuantity)
            put(BOOK_AVAILABLE, bookAvailable)
        }

        val selection = "$BOOK_ID = ?"
        val selectionArgs = arrayOf(bookId.toString())

        val result = db.update(BOOK_TABLE, values, selection, selectionArgs)
        if (result > 0) {
            Log.d("DbHelper", "Book updated successfully")
        } else {
            Log.d("DbHelper", "Failed to update book")
        }
        db.close()
    }

    fun deleteBook(bookId: Int) {
        val db = writableDatabase
        val selection = "$BOOK_ID = ?"
        val selectionArgs = arrayOf(bookId.toString())

        val result = db.delete(BOOK_TABLE, selection, selectionArgs)
        if (result > 0) {
            Log.d("DbHelper", "Book deleted successfully")
        } else {
            Log.d("DbHelper", "Failed to delete book")
        }
        db.close()
    }

    fun getBookByName(bookName: String): Cursor {
        val db = readableDatabase
        val projection = arrayOf(BOOK_ID, BOOK_NAME, BOOK_AUTHOR, BOOK_PUBLISHER, BOOK_QUANTITY, BOOK_AVAILABLE)
        val selection = "$BOOK_NAME = ?"
        val selectionArgs = arrayOf(bookName)
        return db.query(BOOK_TABLE, projection, selection, selectionArgs, null, null, null)
    }

    fun getAllBook(): Cursor {
        val db = readableDatabase
        val selectQuery = "SELECT * FROM $BOOK_TABLE"
        return db.rawQuery(selectQuery, null)
    }

    fun addMember(name: String, email: String, phone: String, address: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(MEMBER_NAME, name)
            put(MEMBER_EMAIL, email)
            put(MEMBER_PHONE, phone)
            put(MEMBER_ADDRESS, address)
        }
        db.insert(TABLE_MEMBER, null, values)
        db.close()
    }

    fun getAllMembers(): Cursor {
        val db = readableDatabase
        val selectQuery = "SELECT * FROM $TABLE_MEMBER"
        return db.rawQuery(selectQuery, null)
    }

    fun getMemberByName(memberName: String): Cursor {
        val db = readableDatabase
        val projection = arrayOf(MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, MEMBER_PHONE, MEMBER_ADDRESS)
        val selection = "$MEMBER_NAME = ?"
        val selectionArgs = arrayOf(memberName)
        return db.query(TABLE_MEMBER, projection, selection, selectionArgs, null, null, null)
    }

    fun updateMember(memberId: Int, name: String, email: String, phone: String, address: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(MEMBER_NAME, name)
            put(MEMBER_EMAIL, email)
            put(MEMBER_PHONE, phone)
            put(MEMBER_ADDRESS, address)
        }

        val selection = "$MEMBER_ID = ?"
        val selectionArgs = arrayOf(memberId.toString())

        val result = db.update(TABLE_MEMBER, values, selection, selectionArgs)
        if (result > 0) {
            Log.d("DbHelper", "Member updated successfully")
        } else {
            Log.d("DbHelper", "Failed to update member")
        }
        db.close()
    }

    fun deleteMember(memberId: Int) {
        val db = writableDatabase
        val selection = "$MEMBER_ID = ?"
        val selectionArgs = arrayOf(memberId.toString())

        val result = db.delete(TABLE_MEMBER, selection, selectionArgs)
        if (result > 0) {
            Log.d("DbHelper", "Member deleted successfully")
        } else {
            Log.d("DbHelper", "Failed to delete member")
        }
        db.close()
    }

    fun reserveBook(bookId: Int, memberName: String) {
        val db = writableDatabase

        val cursor = db.query(BOOK_TABLE, arrayOf(BOOK_QUANTITY), "$BOOK_ID=?", arrayOf(bookId.toString()), null, null, null)
        var bookQuantity = 0
        if (cursor?.moveToFirst() == true) {
            val columnIndex = cursor.getColumnIndex(BOOK_QUANTITY)
            if (columnIndex >= 0) {
                bookQuantity = cursor.getInt(columnIndex)
            }
            cursor.close()
        }

        if (bookQuantity > 0) {
            val bookValues = ContentValues().apply {
                put(BOOK_QUANTITY, bookQuantity - 1)
            }
            db.update(BOOK_TABLE, bookValues, "$BOOK_ID=?", arrayOf(bookId.toString()))

            val reserveValues = ContentValues().apply {
                put(RESERVE_BOOK_ID, bookId)
                put(RESERVE_MEMBER_NAME, memberName)
            }
            db.insert(RESERVE_TABLE, null, reserveValues)
        }

        db.close()
    }

    fun getAllReservedBooks(): Cursor {
        val db = readableDatabase
        val selectQuery = """
            SELECT $BOOK_TABLE.$BOOK_NAME, 
                   $BOOK_TABLE.$BOOK_AUTHOR, 
                   $BOOK_TABLE.$BOOK_PUBLISHER, 
                   $RESERVE_TABLE.$RESERVE_MEMBER_NAME 
            FROM $BOOK_TABLE 
            INNER JOIN $RESERVE_TABLE 
            ON $BOOK_TABLE.$BOOK_ID = $RESERVE_TABLE.$RESERVE_BOOK_ID
        """.trimIndent()
        return db.rawQuery(selectQuery, null)
    }

    fun returnBook(bookName: String) {
        val db = writableDatabase

        db.delete(RESERVE_TABLE, "$RESERVE_BOOK_ID = (SELECT $BOOK_ID FROM $BOOK_TABLE WHERE $BOOK_NAME = ?)", arrayOf(bookName))
        db.execSQL("UPDATE $BOOK_TABLE SET $BOOK_QUANTITY = $BOOK_QUANTITY + 1 WHERE $BOOK_NAME = ?", arrayOf(bookName))

        db.close()
    }

    fun getBookSuggestions(query: String): List<String> {
        val suggestions = mutableListOf<String>()
        val db = readableDatabase

        val projection = arrayOf(BOOK_NAME)
        val selection = "$BOOK_NAME LIKE ?"
        val selectionArgs = arrayOf("%$query%")

        val cursor = db.query(BOOK_TABLE, projection, selection, selectionArgs, null, null, null)
        cursor?.use {
            while (it.moveToNext()) {
                val columnIndex = it.getColumnIndex(BOOK_NAME)
                if (columnIndex != -1) {
                    val bookName = it.getString(columnIndex)
                    suggestions.add(bookName)
                }
            }
        }
        db.close()
        return suggestions
    }
}