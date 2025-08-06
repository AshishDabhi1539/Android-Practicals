package com.example.animation4;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        EdgeToEdge.enable(this);

        // Initialize ImageView and set animation
        ImageView splashIcon = findViewById(R.id.splashIcon);
        Animation scaleUp = AnimationUtils.loadAnimation(this, R.anim.scale_up);
        splashIcon.startAnimation(scaleUp);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Transition to MainActivity
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }, 2000); // Duration of the splash screen in milliseconds
    }
}
