package com.example.practical3;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Profile extends AppCompatActivity {

    private TextView textViewProfileDetails;
    private DatabaseHelper databaseHelper;
    private String userEmail;  // To store the logged-in user's email

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        // Apply window insets for edge-to-edge display
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button updateButton = findViewById(R.id.btn1);
        Button deleteButton = findViewById(R.id.btn2);

        // Apply the scale effect to buttons
        applyScaleEffect(updateButton);
        applyScaleEffect(deleteButton);

        // Get the user's email from the Intent
        Intent intent = getIntent();
        userEmail = intent.getStringExtra("USER_EMAIL");

        // Initialize the TextView to display profile details
        textViewProfileDetails = findViewById(R.id.textViewProfileDetails);

        // Initialize the DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Load and display user profile data
        loadProfileData();
    }

    private void loadProfileData() {
        if (userEmail != null) {
            // Fetch the user's profile data based on email
            Cursor cursor = databaseHelper.getUserDataByEmail(userEmail);
            if (cursor != null && cursor.moveToFirst()) {
                int nameIndex = cursor.getColumnIndex("name");
                int emailIndex = cursor.getColumnIndex("email");
                int contactIndex = cursor.getColumnIndex("contact");
                int genderIndex = cursor.getColumnIndex("gender");

                // Check each index before accessing it
                String name = (nameIndex != -1) ? cursor.getString(nameIndex) : "N/A";
                String email = (emailIndex != -1) ? cursor.getString(emailIndex) : "N/A";
                String contact = (contactIndex != -1) ? cursor.getString(contactIndex) : "N/A";
                String gender = (genderIndex != -1) ? cursor.getString(genderIndex) : "N/A";

                String profileDetails = "Name: " + name + "\n" +
                        "Email: " + email + "\n" +
                        "Contact: " + contact + "\n" +
                        "Gender: " + gender;

                textViewProfileDetails.setText(profileDetails);
            } else {
                Toast.makeText(this, "No profile data found", Toast.LENGTH_SHORT).show();
            }
            if (cursor != null) {
                cursor.close();
            }
        } else {
            Toast.makeText(this, "User email is null", Toast.LENGTH_SHORT).show();
        }
    }

    // Method to apply scale animation on button press
    private void applyScaleEffect(View view) {
        view.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).start();
                    break;
                case MotionEvent.ACTION_UP:
                    v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100).start();
                    v.performClick(); // Trigger the click event
                    break;
                case MotionEvent.ACTION_CANCEL:
                    v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100).start();
                    break;
            }
            return true; // Indicate that we handled the touch event
        });
    }
}
