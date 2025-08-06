package pa.lab.listviewandrecyclerview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnList, btnRecycler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnList = (Button)findViewById(R.id.btnListView);
        btnRecycler = (Button)findViewById(R.id.btnRecyclerView);

    }

    @Override
    protected void onStart(){
        super.onStart();

        btnList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(MainActivity.this, "SIGN IN SUCCESSFULLY", Toast.LENGTH_SHORT).show();
                Toast t= new Toast(getApplicationContext());
                t.makeText(getApplicationContext(),"abcd", Toast.LENGTH_LONG);
                Intent i = new Intent(getApplicationContext(),ListViewActivity.class);
                startActivity(i);

            }
        });

        btnRecycler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(getApplicationContext(),RecyclerViewActivity.class);
                startActivity(i);

            }
        });

    }
}