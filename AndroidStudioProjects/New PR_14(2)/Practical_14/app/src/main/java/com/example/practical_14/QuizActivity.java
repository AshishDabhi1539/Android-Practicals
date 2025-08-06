package com.example.practical_14;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuizActivity extends AppCompatActivity {
    private TextView tvQuestion;
    private RadioGroup rgOptions;
    private RadioButton rbOptionA, rbOptionB, rbOptionC, rbOptionD;
    private Button btnNext;

    private int currentQuestionIndex = 0;
    private int score = 0;

    private String[][] questions = {
            {"What is the capital of France?", "Paris", "London", "Berlin", "Madrid", "A"},
            {"Who wrote 'Hamlet'?", "Shakespeare", "Dickens", "Tolstoy", "Hemingway", "A"},
            {"What is 2 + 2?", "3", "4", "5", "6", "B"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuestion);
        rgOptions = findViewById(R.id.rgOptions);
        rbOptionA = findViewById(R.id.rbOptionA);
        rbOptionB = findViewById(R.id.rbOptionB);
        rbOptionC = findViewById(R.id.rbOptionC);
        rbOptionD = findViewById(R.id.rbOptionD);
        btnNext = findViewById(R.id.btnNext);

        loadQuestion();

        btnNext.setOnClickListener(v -> {
            checkAnswer();
            currentQuestionIndex++;
            if (currentQuestionIndex < questions.length) {
                loadQuestion();
            } else {
                Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                intent.putExtra("score", score);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestion() {
        rgOptions.clearCheck();
        tvQuestion.setText(questions[currentQuestionIndex][0]);
        rbOptionA.setText(questions[currentQuestionIndex][1]);
        rbOptionB.setText(questions[currentQuestionIndex][2]);
        rbOptionC.setText(questions[currentQuestionIndex][3]);
        rbOptionD.setText(questions[currentQuestionIndex][4]);
    }

    private void checkAnswer() {
        int selectedId = rgOptions.getCheckedRadioButtonId();
        if (selectedId != -1) {
            RadioButton selectedRadioButton = findViewById(selectedId);
            String selectedOption = selectedRadioButton.getText().toString();

            // Compare the selected option with the correct answer
            String correctOption = questions[currentQuestionIndex][5]; // Correct answer is stored in column 5
            if (selectedOption.equals(questions[currentQuestionIndex][correctOption.equals("A") ? 1 : correctOption.equals("B") ? 2 : correctOption.equals("C") ? 3 : 4])) {
                score++;
            }
        }
    }
}
