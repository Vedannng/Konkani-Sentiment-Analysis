package com.google.konkani_sentiment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class UserActivity extends AppCompatActivity {

    private Button backButton, logoutButton, profileButton;
    private FirebaseAuth mAuth;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        // ✅ Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // ✅ Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("SearchHistory", MODE_PRIVATE);

        // ✅ Find views
        backButton = findViewById(R.id.backBtn3);
        logoutButton = findViewById(R.id.logoutBtn);
        profileButton = findViewById(R.id.profile1);

        // ✅ Back button → navigate to HomeActivity
        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(UserActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        });

        // ✅ Profile button → navigate to ProfileActivity
        profileButton.setOnClickListener(v -> {
            Intent intent = new Intent(UserActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        // ✅ Logout button → Firebase logout + redirect
        logoutButton.setOnClickListener(v -> logoutUser());
    }

    private void logoutUser() {
        clearSearchHistory(); // Clear stored data

        if (mAuth != null) {
            mAuth.signOut(); // Firebase Sign-Out
        }

        Toast.makeText(UserActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        redirectToLogin();
    }

    private void clearSearchHistory() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove("history"); // Clear saved search history
        editor.apply();
    }

    private void redirectToLogin() {
        Intent intent = new Intent(UserActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
