package pa.lab.listviewandrecyclerview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.List;

public class ListViewActivity extends AppCompatActivity {

    ListView listView;
    // Array of strings...
    List<String> mobileArray;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view);
        listView = (ListView) findViewById(R.id.lvPhoneAndOS);

        mobileArray = Arrays.asList(new String[]{"Android", "IPhone", "WindowsMobile", "Blackberry",
                "WebOS", "Ubuntu", "Windows7", "Max OS X", "Android", "IPhone", "WindowsMobile", "Blackberry",
                "WebOS", "Ubuntu", "Windows7", "Max OS X", "Android", "IPhone", "WindowsMobile", "Blackberry",
                "WebOS", "Ubuntu", "Windows7", "Max OS X", "Android", "IPhone", "WindowsMobile", "Blackberry",
                "WebOS", "Ubuntu", "Windows7", "Max OS X"});

        ArrayAdapter adapter = new ArrayAdapter<String>(this, R.layout.listview_item, mobileArray);
        listView.setAdapter(adapter);

    }

    @Override
    protected void onStart(){
        super.onStart();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                View v = (View)parent.getSelectedItem();

//                TextView tv = (TextView)findViewById(v);

                mobileArray.set(position,position+"");

                TextView tv = (TextView) view;

//                v.setText(position+"");


                tv.setText(position+"");

            }
        });

    }
}