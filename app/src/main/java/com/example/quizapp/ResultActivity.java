package com.example.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class ResultActivity extends AppCompatActivity {

    TextView tvScore, tvUsername, highScoreText;
    Button btnRestart;

    @Override


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Initialize views
        tvScore = findViewById(R.id.tvScore);
        tvUsername = findViewById(R.id.tvUsername);
        highScoreText = findViewById(R.id.highScoreText);
        btnRestart = findViewById(R.id.btnRestart);

        // Get data from intent
        String username = getIntent().getStringExtra("username");
        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);

        tvUsername.setText("User: " + username);
        tvScore.setText("Your Score: " + score + "/" + total);

        // Get shared preferences
        SharedPreferences prefs = getSharedPreferences("quizApp", MODE_PRIVATE);
        int highScore = prefs.getInt("highScore", 0);

        // Check if new high score
        if (score > highScore) {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putInt("highScore", score);
            editor.apply();
            highScore = score; // update for display
        }

        highScoreText.setText("High Score: " + highScore);

        Button leaderboardButton = findViewById(R.id.leaderboardButton);
        leaderboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ResultActivity.this, LeaderboardActivity.class));
            }
        });





        // Restart button click
        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
