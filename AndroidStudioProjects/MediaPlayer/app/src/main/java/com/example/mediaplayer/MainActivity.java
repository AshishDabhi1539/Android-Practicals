package com.example.mediaplayer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Set window insets listener for edge-to-edge layout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize buttons
        Button audioButton = findViewById(R.id.audioButton);
        Button videoButton = findViewById(R.id.videoButton);
        Button galleryButton = findViewById(R.id.galleryButton);

        // Set up button click listeners
        audioButton.setOnClickListener(view -> startActivity(new Intent(MainActivity.this, activity_audio_player.class)));
        //videoButton.setOnClickListener(view -> startActivity(new Intent(MainActivity.this, VideoPlayerActivity.class)));
        //galleryButton.setOnClickListener(view -> startActivity(new Intent(MainActivity.this, GalleryActivity.class)));*/
    }

    // Handle click for the audio button using a method reference
    public void handleClick1(View view) {
        Intent intent = new Intent(this, activity_audio_player.class);
        startActivity(intent);
    }
}
