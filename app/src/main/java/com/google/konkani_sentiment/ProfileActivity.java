package com.google.konkani_sentiment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileActivity extends AppCompatActivity {

    private ImageButton homeButton, userButton, historyButton;
    private EditText usernameEditText, emailEditText;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // ✅ Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // ✅ Initialize UI elements
        homeButton = findViewById(R.id.home);
        userButton = findViewById(R.id.user);
        historyButton = findViewById(R.id.history);
        usernameEditText = findViewById(R.id.editTextText3);
        emailEditText = findViewById(R.id.editTextText);

        // ✅ Load current user info
        loadUserInfo();

        // ✅ Navigate buttons
        userButton.setOnClickListener(v -> finish()); // go back

        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        });

//        historyButton.setOnClickListener(v -> {
//            Intent intent = new Intent(ProfileActivity.this, HistoryActivity.class);
//            startActivity(intent);
//        });
    }

    private void loadUserInfo() {
        FirebaseUser user = mAuth.getCurrentUser();
        if (user != null) {
            String username = user.getDisplayName();
            String email = user.getEmail();

            if (username != null && !username.isEmpty()) {
                usernameEditText.setText(username);
            }

            if (email != null && !email.isEmpty()) {
                emailEditText.setText(email);
            }
        }
    }
}
