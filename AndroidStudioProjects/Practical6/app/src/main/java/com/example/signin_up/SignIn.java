package com.example.signin_up;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;  // Correct import

public class SignIn extends AppCompatActivity {

    EditText etUsername, etPswrd;
    Button btLogin;
    String username = "admin", password = "admin";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_in);

        etUsername = findViewById(R.id.editTextEmail);
        etPswrd = findViewById(R.id.editTextPassword);
        btLogin = findViewById(R.id.buttonSignIn);
    }

    @Override
    protected void onStart() {
        super.onStart();


        btLogin.setOnClickListener(new View.OnClickListener() {  // Using the correct View class
            @Override
            public void onClick(View view) {
                String user = etUsername.getText().toString();
                String pw = etPswrd.getText().toString();

                Log.d("abcde", user);
                Log.d("abcde", pw);

                if (user.equals(username) && pw.equals(password)) {
                    Toast.makeText(SignIn.this, "SignIn Successful", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(getApplicationContext(), MainActivity2.class);
                    startActivity(i);
                } else {
                    Toast.makeText(SignIn.this, "Incorrect Username or Password", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
