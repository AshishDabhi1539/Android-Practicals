package com.example.animation4;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private ImageView imageView1, imageView2;
    private TextView pleaseWaitText,textView;
    private EditText editText;
    private Button button;
    private LinearLayout colorButtonsLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Toggle to dark mode
        //AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);

        // Toggle to light mode
        // AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        // Follow system theme
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);

        //Initialization
        progressBar = findViewById(R.id.progressBar);
        pleaseWaitText = findViewById(R.id.pleaseWaitText);
        imageView1 = findViewById(R.id.imageView1);
        imageView2 = findViewById(R.id.imageView2);
        textView = findViewById(R.id.textView);
        editText = findViewById(R.id.editText);
        button = findViewById(R.id.button);
        Button greenButton = findViewById(R.id.greenButton);
        Button redButton = findViewById(R.id.redButton);
        Button blueButton = findViewById(R.id.blueButton);
        Button yellowButton = findViewById(R.id.yellowButton);
        colorButtonsLayout = findViewById(R.id.colorButtonsLayout);

        progressBar.setVisibility(View.VISIBLE);
        pleaseWaitText.setVisibility(View.VISIBLE);

        // Animation for imageView1
        Animation fadeIn = AnimationUtils.loadAnimation(this,R.anim.fade_in);
        imageView1.startAnimation(fadeIn);

        // Animation for imageView2
        Animation scaleUp1 = AnimationUtils.loadAnimation(this,R.anim.scale_up1);
        imageView2.startAnimation(scaleUp1);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.setVisibility(View.GONE);
                pleaseWaitText.setVisibility(View.GONE);

                textView.setVisibility(View.VISIBLE);
                editText.setVisibility(View.VISIBLE);
                button.setVisibility(View.VISIBLE);
                imageView1.setVisibility(View.VISIBLE);
                imageView2.setVisibility(View.VISIBLE);
                colorButtonsLayout.setVisibility(View.VISIBLE);
            }
        },2000);
        greenButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewById(R.id.main).setBackgroundColor(getResources().getColor(R.color.green));
            }
        });

        redButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewById(R.id.main).setBackgroundColor(getResources().getColor(R.color.red));
            }
        });

        blueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewById(R.id.main).setBackgroundColor(getResources().getColor(R.color.blue));
            }
        });

        yellowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewById(R.id.main).setBackgroundColor(getResources().getColor(R.color.yellow));
            }
        });
    }
}