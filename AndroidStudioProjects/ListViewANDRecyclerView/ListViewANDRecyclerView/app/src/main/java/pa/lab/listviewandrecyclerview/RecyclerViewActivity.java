package pa.lab.listviewandrecyclerview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerViewActivity extends AppCompatActivity {

    ArrayList<Contact> contacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        // Lookup the recyclerview in activity layout
        RecyclerView rvContacts = (RecyclerView) findViewById(R.id.rvContacts);

        // Initialize contacts
        contacts = Contact.createContactsList(20);
        // Create adapter passing in the sample user data
        ContactsAdapter adapter = new ContactsAdapter(contacts);
        // Attach the adapter to the recyclerview to populate items
        rvContacts.setAdapter(adapter);
        // Set layout manager to position the items
        rvContacts.setLayoutManager(new LinearLayoutManager(this));

    }

    public static class Contact {
        private String mName;
        private boolean mOnline;

        public Contact(String name, boolean online) {
            mName = name;
            mOnline = online;
        }

        public String getName() {
            return mName;
        }

        public boolean isOnline() {
            return mOnline;
        }

        private static int lastContactId = 0;

        public static ArrayList<Contact> createContactsList(int numContacts) {

            ArrayList<Contact> contacts = new ArrayList<Contact>();

            for (int i = 1; i <= numContacts; i++) {
                contacts.add(new Contact("Person " + ++lastContactId, i <= numContacts / 2));
            }

            return contacts;
        }
    }
}