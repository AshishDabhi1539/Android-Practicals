package com.example.practical3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WelcomeFile extends AppCompatActivity {

    private String userEmail;  // Variable to store logged-in user's email

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome_file);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get the user's name and email from the Intent
        Intent intent = getIntent();
        String userName = intent.getStringExtra("USER_NAME");
        userEmail = intent.getStringExtra("USER_EMAIL");  // Retrieve the user's email

        // Display the user's name in the TextView
        TextView welcomeText = findViewById(R.id.text1);
        welcomeText.setText("Hi " + userName + "!");

        // Find the profile button by its ID
        Button profileButton = findViewById(R.id.btn1);

        // Set an onClickListener for the profile button
        profileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (userEmail != null) {
                    Intent intent = new Intent(WelcomeFile.this, Profile.class);
                    intent.putExtra("USER_EMAIL", userEmail);  // Pass the email to Profile
                    startActivity(intent);
                } else {
                    Toast.makeText(WelcomeFile.this, "User email is null in WelcomeFile", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}