package com.example.practical_14;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "quiz.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_QUESTIONS = "questions";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_QUESTION = "question";
    private static final String COLUMN_OPTION1 = "option1";
    private static final String COLUMN_OPTION2 = "option2";
    private static final String COLUMN_OPTION3 = "option3";
    private static final String COLUMN_CORRECT_ANSWER = "correct_answer";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_QUESTIONS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_QUESTION + " TEXT, "
                + COLUMN_OPTION1 + " TEXT, "
                + COLUMN_OPTION2 + " TEXT, "
                + COLUMN_OPTION3 + " TEXT, "
                + COLUMN_CORRECT_ANSWER + " INTEGER)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUESTIONS);
        onCreate(db);
    }

    // Add a question to the database
    public void addQuestion(Quiz question) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_QUESTION, question.getQuestion());
        values.put(COLUMN_OPTION1, question.getOptions()[0]);
        values.put(COLUMN_OPTION2, question.getOptions()[1]);
        values.put(COLUMN_OPTION3, question.getOptions()[2]);
        values.put(COLUMN_CORRECT_ANSWER, question.getCorrectAnswerIndex());

        db.insert(TABLE_QUESTIONS, null, values);
        db.close();
    }

    // Get all questions from the database
    public List<Quiz> getAllQuestions() {
        List<Quiz> questionsList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_QUESTIONS, null);

        if (cursor.moveToFirst()) {
            do {
                String question = cursor.getString(cursor.getColumnIndex(COLUMN_QUESTION));
                String option1 = cursor.getString(cursor.getColumnIndex(COLUMN_OPTION1));
                String option2 = cursor.getString(cursor.getColumnIndex(COLUMN_OPTION2));
                String option3 = cursor.getString(cursor.getColumnIndex(COLUMN_OPTION3));
                int correctAnswer = cursor.getInt(cursor.getColumnIndex(COLUMN_CORRECT_ANSWER));

                Quiz quiz = new Quiz(question, new String[]{option1, option2, option3}, correctAnswer);
                questionsList.add(quiz);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return questionsList;
    }
}
