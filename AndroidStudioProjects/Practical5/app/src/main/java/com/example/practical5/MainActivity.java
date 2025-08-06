package com.example.practical5;

import android.os.Bundle;
import android.util.Log;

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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Log.i("Test1-7","onCreate Method Executed");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("Test1-7", "onStart Method Executed");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("Test1-7", "onResume Method Executed");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("Test1-7", "onPause Method Executed");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("Test1-7", "onStop Method Executed");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("Test1-7", "onRestart Method Executed");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("Test1-7", "onDestroy Method Executed");
    }
}