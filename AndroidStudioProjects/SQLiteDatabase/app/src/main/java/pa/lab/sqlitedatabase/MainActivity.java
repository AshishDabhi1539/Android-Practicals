package pa.lab.sqlitedatabase;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName, editTextContact;
    private ListView listViewContacts;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> contactsList;
    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        editTextContact = findViewById(R.id.editTextContact);
        listViewContacts = findViewById(R.id.listViewContacts);
        Button buttonAdd = findViewById(R.id.buttonAdd);
        Button buttonUpdate = findViewById(R.id.buttonUpdate);
        Button buttonDelete = findViewById(R.id.buttonDelete);

        contactsList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactsList);
        listViewContacts.setAdapter(adapter);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        database = dbHelper.getWritableDatabase();

        loadContacts();

        buttonAdd.setOnClickListener(view -> addContact());
        buttonUpdate.setOnClickListener(view -> updateContact());
        buttonDelete.setOnClickListener(view -> deleteContact());

        listViewContacts.setOnItemClickListener((parent, view, position, id) -> {
            String selectedContact = contactsList.get(position);
            String[] parts = selectedContact.split(" - ");
            editTextName.setText(parts[0]);
            editTextContact.setText(parts[1]);
        });
    }

    private void addContact() {
        String name = editTextName.getText().toString();
        String contact = editTextContact.getText().toString();
        if (!name.isEmpty() && !contact.isEmpty()) {
            ContentValues values = new ContentValues();
            values.put("name", name);
            values.put("contact", contact);
            database.insert("contacts", null, values);
            loadContacts();
            clearFields();
            Toast.makeText(this, "Contact Added", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateContact() {
        String name = editTextName.getText().toString();
        String contact = editTextContact.getText().toString();
        if (!name.isEmpty() && !contact.isEmpty()) {
            ContentValues values = new ContentValues();
            values.put("name", name);
            values.put("contact", contact);
            database.update("contacts", values, "name=?", new String[]{name});
            loadContacts();
            clearFields();
            Toast.makeText(this, "Contact Updated", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteContact() {
        String name = editTextName.getText().toString();
        if (!name.isEmpty()) {
            database.delete("contacts", "name=?", new String[]{name});
            loadContacts();
            clearFields();
            Toast.makeText(this, "Contact Deleted", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadContacts() {
        contactsList.clear();
        Cursor cursor = database.query("contacts", null, null, null, null, null, null);
        while (cursor.moveToNext()) {
            Log.d("TestingDbId2",""+cursor.getString(0));
            @SuppressLint("Range") String name = cursor.getString(cursor.getColumnIndex("name"));
            @SuppressLint("Range") String contact = cursor.getString(cursor.getColumnIndex("contact"));
            contactsList.add(name + " - " + contact);
            Log.d("TestingDbId",""+cursor.getString(1));
            Log.d("TestingDbId",""+cursor.getString(2));
        }

        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void clearFields() {
        editTextName.setText("");
        editTextContact.setText("");
    }

    private static class DatabaseHelper extends SQLiteOpenHelper {
        private static final String DATABASE_NAME = "contacts.db";
        private static final int DATABASE_VERSION = 1;

        public DatabaseHelper(MainActivity context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE contacts (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, contact TEXT)");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS contacts");
            onCreate(db);
        }
    }
}