package com.example.astrologyapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    private Spinner horoscopeSpinner;
    private Button showButton;
    private TextView outputText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        horoscopeSpinner = findViewById(R.id.horoscope_spinner);
        showButton = findViewById(R.id.show_button);
        outputText = findViewById(R.id.output_text);

        // Set up spinner with the string-array from resources
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.horoscope_signs,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        horoscopeSpinner.setAdapter(adapter);

        // Set button click listener
        showButton.setOnClickListener(v -> {
            String selectedSign = horoscopeSpinner.getSelectedItem().toString();
            fetchHoroscope(selectedSign);
        });
    }

    private void fetchHoroscope(String sign) {
        new Thread(() -> {
            String urlString = "https://horoscope-app-api.vercel.app/api/v1/get-horoscope/daily?sign=" + sign.toLowerCase() + "&day=TODAY";
            try {
                // Create URL and open connection
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);

                // Check response code
                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    // Read response
                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();

                    // Log the full response for debugging
                    String fullResponse = response.toString();
                    System.out.println("API Response: " + fullResponse);

                    // Parse the response
                    String horoscope = parseHoroscope(fullResponse);

                    // Update UI
                    runOnUiThread(() -> outputText.setText(horoscope));
                } else {
                    // Log error details
                    String errorMessage = "HTTP Error: " + responseCode + " - " + connection.getResponseMessage();
                    System.err.println(errorMessage);
                    runOnUiThread(() -> outputText.setText(errorMessage));
                }
                connection.disconnect();
            } catch (Exception e) {
                // Log exception details
                String exceptionMessage = "Exception: " + e.getMessage();
                e.printStackTrace(); // Print full stack trace to console
                runOnUiThread(() -> outputText.setText(exceptionMessage));
            }
        }).start();
    }

    private String parseHoroscope(String responseBody) {
        try {
            JSONObject jsonObject = new JSONObject(responseBody);

            // Log the parsed JSON for debugging
            System.out.println("Parsed JSON: " + jsonObject.toString());

            // Extract the "data" object
            JSONObject dataObject = jsonObject.optJSONObject("data");

            if (dataObject != null) {
                // Extract the "horoscope_data" field
                return dataObject.optString("horoscope_data", "No horoscope available");
            } else {
                // Log if "data" is null or not found
                return "No horoscope data found in response.";
            }
        } catch (Exception e) {
            e.printStackTrace(); // Log parsing error for debugging
            return "Error parsing horoscope data: " + e.getMessage();
        }
    }


}
