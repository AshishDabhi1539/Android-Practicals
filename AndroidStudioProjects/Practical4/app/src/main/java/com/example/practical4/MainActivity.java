package com.example.practical4;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        final TextView textView = findViewById(R.id.Text1);
        Button button = findViewById(R.id.Btn1);
        ImageView imageView = findViewById(R.id.imageView1);
        Button iconButton = findViewById(R.id.Btn2);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setText(R.string.hello_android);
            }
        });

        iconButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setText(R.string.icon_button_clicked);
                imageView.setImageResource(R.drawable.i1);
            }
        });
    }
}