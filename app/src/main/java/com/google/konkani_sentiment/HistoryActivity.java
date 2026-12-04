package com.google.konkani_sentiment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HistoryActivity extends AppCompatActivity {

    private ImageButton homeButton, userButton, historyButton;
    private ListView historyListView;
    private SharedPreferences sharedPreferences;
    private ArrayAdapter<String> adapter;
    private List<String> historyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_history);

        // Initialize buttons and list view
        homeButton = findViewById(R.id.home);
        userButton = findViewById(R.id.user);
        historyButton = findViewById(R.id.history);
        historyListView = findViewById(R.id.historyListView);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("SearchHistory", MODE_PRIVATE);
        loadSearchHistory();

        // 🏠 Home button → navigate to HomeActivity
        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(HistoryActivity.this, HomeActivity.class);
            startActivity(intent);
        });

        // 👤 User button → navigate to UserActivity
        userButton.setOnClickListener(v -> {
            Intent intent = new Intent(HistoryActivity.this, UserActivity.class);
            startActivity(intent);
        });

        // 📜 History button → show toast or remain on page (optional)
        historyButton.setOnClickListener(v -> {
            // Optional: Toast or disabled since already on History page
        });
    }

    // Load saved search history from SharedPreferences
    private void loadSearchHistory() {
        Set<String> historySet = sharedPreferences.getStringSet("history", null);
        historyList = new ArrayList<>();

        if (historySet != null) {
            historyList.addAll(historySet);
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, historyList);
        historyListView.setAdapter(adapter);
    }
}
