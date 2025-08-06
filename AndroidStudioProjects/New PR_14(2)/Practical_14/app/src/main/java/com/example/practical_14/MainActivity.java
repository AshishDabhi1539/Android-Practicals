package com.example.practical_14;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btnStartQuiz, btnViewHistory;
    private TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnStartQuiz = findViewById(R.id.btnStartQuiz);
        btnViewHistory = findViewById(R.id.btnViewHistory);
        tvSummary = findViewById(R.id.tvSummary);

        btnStartQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            startActivity(intent);
        });

        btnViewHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });

        loadSummary();
    }

    private void loadSummary() {
        DatabaseHelper db = new DatabaseHelper(this);
        Cursor cursor = db.getAllAttempts();

        int totalAttempts = 0;
        int maxScore = 0;

        if (cursor.moveToFirst()) {
            do {
                totalAttempts++;
                int score = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_SCORE));
                if (score > maxScore) {
                    maxScore = score;
                }
            } while (cursor.moveToNext());
        }

        cursor.close();

        tvSummary.setText("Total Attempts: " + totalAttempts + "\nMax Score: " + maxScore);
    }
}

