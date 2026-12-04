package com.google.konkani_sentiment;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import android.content.Intent;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class HomeActivity extends AppCompatActivity {

    EditText userInput;
    Button submitBtn;
    ImageButton homeBtn, userBtn, historyBtn;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize views
        userInput = findViewById(R.id.userInput);
        submitBtn = findViewById(R.id.submit);
        homeBtn = findViewById(R.id.home);
        userBtn = findViewById(R.id.user);
        historyBtn = findViewById(R.id.history);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("SearchHistory", MODE_PRIVATE);

        // ✅ Submit button click → save input to history + go to SearchActivity
        submitBtn.setOnClickListener(v -> {
            String text = userInput.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(HomeActivity.this, "Please enter text", Toast.LENGTH_SHORT).show();
            } else {
                saveToHistory(text);

                // ✅ Redirect to SearchActivity with entered text
                Intent intent = new Intent(HomeActivity.this, SearchActivity.class);
                intent.putExtra("user_text", text);
                startActivity(intent);
            }
        });

        // Home button click
        homeBtn.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "Already on Home screen", Toast.LENGTH_SHORT).show()
        );

        // User button click → open UserActivity
        userBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, UserActivity.class);
            startActivity(intent);
        });

        // History button click → open HistoryActivity
        historyBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, HistoryActivity.class);
            startActivity(intent);
        });
    }

    // ✅ Save user input to SharedPreferences
    private void saveToHistory(String input) {
        Set<String> historySet = sharedPreferences.getStringSet("history", new HashSet<>());
        historySet.add(input); // add new input
        sharedPreferences.edit().putStringSet("history", historySet).apply();
    }
}
