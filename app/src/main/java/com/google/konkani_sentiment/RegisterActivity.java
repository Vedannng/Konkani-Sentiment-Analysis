package com.google.konkani_sentiment;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class RegisterActivity extends AppCompatActivity {

    EditText fullname, email, password;
    Button registerBtn;
    TextView createtext;
    FirebaseAuth auth; // 🔥 Firebase Authentication instance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize views
        fullname = findViewById(R.id.fullname);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        registerBtn = findViewById(R.id.registerBtn);
        createtext = findViewById(R.id.createtext);

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance();

        // Handle registration button click
        registerBtn.setOnClickListener(v -> {
            String name = fullname.getText().toString().trim();
            String mail = email.getText().toString().trim();
            String pass = password.getText().toString().trim();

            if (name.isEmpty() || mail.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (!Patterns.EMAIL_ADDRESS.matcher(mail).matches()) {
                Toast.makeText(this, "Enter a valid email", Toast.LENGTH_SHORT).show();
            } else if (pass.length() < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            } else {
                registerUser(name, mail, pass);
            }
        });

        // Handle "Already have an account?" click
        createtext.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void registerUser(String name, String email, String password) {
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // ✅ Registration success
                        FirebaseUser user = auth.getCurrentUser();

                        if (user != null) {
                            // Optionally, update display name
                            user.updateProfile(new com.google.firebase.auth.UserProfileChangeRequest.Builder()
                                    .setDisplayName(name)
                                    .build());
                        }

                        Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();

                        // Go to HomeActivity and pass user name
                        Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
                        intent.putExtra("userName", name);
                        startActivity(intent);
                        finish();
                    } else {
                        // ❌ Registration failed
                        Toast.makeText(this, "Registration failed: " +
                                task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}
