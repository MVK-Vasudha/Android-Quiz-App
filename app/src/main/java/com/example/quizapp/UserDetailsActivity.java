package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class UserDetailsActivity extends AppCompatActivity {
    EditText nameEditText, rollEditText;
    Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        nameEditText = findViewById(R.id.nameEditText);
        rollEditText = findViewById(R.id.rollEditText);
        saveButton = findViewById(R.id.saveButton);

        saveButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString();
            String roll = rollEditText.getText().toString();
            String email = FirebaseAuth.getInstance().getCurrentUser().getEmail();

            if (!name.isEmpty() && !roll.isEmpty()) {
                FirebaseDatabase.getInstance().getReference("users")
                        .child(FirebaseAuth.getInstance().getUid())
                        .setValue(new User(name, roll, email));

                Intent intent = new Intent(UserDetailsActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
