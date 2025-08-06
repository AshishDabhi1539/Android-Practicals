package com.example.practical_14;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView questionText, scoreText;
    private RadioGroup optionsGroup;
    private Button submitBtn, restartBtn;
    private int currentQuestionIndex = 0;
    private int score = 0;

    private Quiz[] quizQuestions = {
            new Quiz("What is the capital of France?", new String[]{"Berlin", "Madrid", "Paris"}, 2),
            new Quiz("Which planet is known as the Red Planet?", new String[]{"Earth", "Mars", "Jupiter"}, 1),
            new Quiz("Which programming language is used for Android development?", new String[]{"Java", "Python", "C++"}, 0)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DatabaseHelper dbHelper = new DatabaseHelper(this);

        // Add questions to the database only once
        if (dbHelper.getAllQuestions().isEmpty()) {
            dbHelper.addQuestion(new Quiz("What is the capital of France?", new String[]{"Berlin", "Madrid", "Paris"}, 2));
            dbHelper.addQuestion(new Quiz("Which planet is known as the Red Planet?", new String[]{"Earth", "Mars", "Jupiter"}, 1));
            dbHelper.addQuestion(new Quiz("Which programming language is used for Android development?", new String[]{"Java", "Python", "C++"}, 0));
        }

        // Load questions from the database
        List<Quiz> questionsFromDB = dbHelper.getAllQuestions();
        quizQuestions = questionsFromDB.toArray(new Quiz[0]);

        // Initialize UI elements
        questionText = findViewById(R.id.questionText);
        scoreText = findViewById(R.id.scoreText);
        optionsGroup = findViewById(R.id.optionsGroup);
        submitBtn = findViewById(R.id.submitBtn);
        restartBtn = findViewById(R.id.restartBtn);

        // Display the first question
        loadQuestion(currentQuestionIndex);


        // Set up the submit button click listener
        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
                currentQuestionIndex++;
                if (currentQuestionIndex < quizQuestions.length) {
                    loadQuestion(currentQuestionIndex);
                } else {
                    displayScore();
                    showRestartButton();  // Show restart button after the game is complete
                }
            }
        });

        // Set up the restart button click listener
        restartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                restartGame();  // Restart the game when the restart button is clicked
            }
        });
    }

    // Load question and options into the UI
    private void loadQuestion(int index) {
        // Clear previous RadioButton selection
        optionsGroup.clearCheck();

        Quiz currentQuestion = quizQuestions[index];
        questionText.setText(currentQuestion.getQuestion());
        ((RadioButton) findViewById(R.id.option1)).setText(currentQuestion.getOptions()[0]);
        ((RadioButton) findViewById(R.id.option2)).setText(currentQuestion.getOptions()[1]);
        ((RadioButton) findViewById(R.id.option3)).setText(currentQuestion.getOptions()[2]);

        // Update the submit button text based on whether it is the last question
        if (index == quizQuestions.length - 1) {
            submitBtn.setText("Submit");  // Last question, change text to Submit
        } else {
            submitBtn.setText("Next");  // Not the last question, set text to Next
        }
    }

    // Check if the selected answer is correct
    private void checkAnswer() {
        int selectedAnswerIndex = -1;

        if (optionsGroup.getCheckedRadioButtonId() != -1) {
            RadioButton selectedRadioButton = findViewById(optionsGroup.getCheckedRadioButtonId());

            if (selectedRadioButton.getId() == R.id.option1) selectedAnswerIndex = 0;
            else if (selectedRadioButton.getId() == R.id.option2) selectedAnswerIndex = 1;
            else if (selectedRadioButton.getId() == R.id.option3) selectedAnswerIndex = 2;

            // Check if the selected answer is correct
            Quiz currentQuestion = quizQuestions[currentQuestionIndex];
            if (selectedAnswerIndex == currentQuestion.getCorrectAnswerIndex()) {
                score++;
            }
        }
    }

    // Display final score
    private void displayScore() {
        scoreText.setText("Your Score: " + score);
        submitBtn.setEnabled(false);
    }

    // Show the restart button after the quiz is complete
    private void showRestartButton() {
        restartBtn.setVisibility(View.VISIBLE);  // Make restart button visible
    }

    // Restart the game by resetting score and question index
    private void restartGame() {
        score = 0;
        currentQuestionIndex = 0;
        loadQuestion(currentQuestionIndex);
        scoreText.setText("Score: 0");
        submitBtn.setEnabled(true);
        restartBtn.setVisibility(View.GONE);  // Hide restart button after restarting
    }
}
