package com.example.quizapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView questionTextView, totalQuestionTextView, timerTextView, explanationTextView;
    Button ansA, ansB, ansC, ansD, btn_submit;
    ProgressBar progressBar;

    int score = 0;
    int totalQuestions = QuestionAnswer.question.length;
    int currentQuestionIndex = 0;
    String selectedAnswer = "";
    String username;

    CountDownTimer countDownTimer;
    final int timerSeconds = 30;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        explanationTextView = findViewById(R.id.explanationTextView);
        username = getIntent().getStringExtra("username");


        questionTextView = findViewById(R.id.question);
        totalQuestionTextView = findViewById(R.id.total_question);
        timerTextView = findViewById(R.id.timer_text);
        progressBar = findViewById(R.id.progressBar);

        ansA = findViewById(R.id.ans_a);
        ansB = findViewById(R.id.ans_b);
        ansC = findViewById(R.id.ans_c);
        ansD = findViewById(R.id.ans_d);
        btn_submit = findViewById(R.id.btn_submit);

        ansA.setOnClickListener(this);
        ansB.setOnClickListener(this);
        ansC.setOnClickListener(this);
        ansD.setOnClickListener(this);
        btn_submit.setOnClickListener(this);

        totalQuestionTextView.setText("Total Questions: " + totalQuestions);
        progressBar.setMax(totalQuestions);

        loadNewQuestion();
    }

    private void loadNewQuestion() {
        if (countDownTimer != null) countDownTimer.cancel();

        if (currentQuestionIndex == totalQuestions) {
            finishQuiz();
            return;
        }

        // ✅ Fix: Update question number here
        totalQuestionTextView.setText("Question " + (currentQuestionIndex + 1) + " of " + totalQuestions);

        questionTextView.setText(QuestionAnswer.question[currentQuestionIndex]);
        ansA.setText(QuestionAnswer.choices[currentQuestionIndex][0]);
        ansB.setText(QuestionAnswer.choices[currentQuestionIndex][1]);
        ansC.setText(QuestionAnswer.choices[currentQuestionIndex][2]);
        ansD.setText(QuestionAnswer.choices[currentQuestionIndex][3]);

        selectedAnswer = "";
        resetButtonColors();
        progressBar.setProgress(currentQuestionIndex + 1);

        explanationTextView.setVisibility(View.GONE);
        enableButtons(true);

        startTimer();
    }


    private void startTimer() {
        countDownTimer = new CountDownTimer(timerSeconds * 1000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timerTextView.setText("Time left: " + millisUntilFinished / 1000 + "s");
            }

            @Override
            public void onFinish() {
                currentQuestionIndex++;
                loadNewQuestion();
            }
        }.start();
    }

    private void finishQuiz() {
        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("username", username);
        intent.putExtra("score", score);
        intent.putExtra("total", totalQuestions);
        startActivity(intent);
        finish();


    }

    private void resetButtonColors() {
        ansA.setBackgroundColor(Color.WHITE);
        ansB.setBackgroundColor(Color.WHITE);
        ansC.setBackgroundColor(Color.WHITE);
        ansD.setBackgroundColor(Color.WHITE);
    }

    private void enableButtons(boolean enabled) {
        ansA.setEnabled(enabled);
        ansB.setEnabled(enabled);
        ansC.setEnabled(enabled);
        ansD.setEnabled(enabled);
        btn_submit.setEnabled(enabled);
    }

    @Override
    public void onClick(View view) {
        Button clickedButton = (Button) view;

        if (clickedButton.getId() == R.id.btn_submit) {
            if (!selectedAnswer.isEmpty()) {
                countDownTimer.cancel();

                String correctAnswer = QuestionAnswer.correctAnswers[currentQuestionIndex];
                String explanation = QuestionAnswer.explanations[currentQuestionIndex];

                if (selectedAnswer.equals(correctAnswer)) {
                    score++;
                }

                highlightCorrectAnswer(correctAnswer);

                // Show explanation
                explanationTextView.setText("Explanation: " + explanation);
                explanationTextView.setVisibility(View.VISIBLE);

                // Disable buttons during explanation time
                enableButtons(false);

                // Move to next question after 10 seconds
                new android.os.Handler().postDelayed(() -> {
                    currentQuestionIndex++;
                    loadNewQuestion();
                }, 10000);
            }
        } else {
            selectedAnswer = clickedButton.getText().toString();
            resetButtonColors();
            clickedButton.setBackgroundColor(Color.YELLOW);
        }
    }

    private void highlightCorrectAnswer(String correctAnswer) {
        if (ansA.getText().equals(correctAnswer)) ansA.setBackgroundColor(Color.GREEN);
        if (ansB.getText().equals(correctAnswer)) ansB.setBackgroundColor(Color.GREEN);
        if (ansC.getText().equals(correctAnswer)) ansC.setBackgroundColor(Color.GREEN);
        if (ansD.getText().equals(correctAnswer)) ansD.setBackgroundColor(Color.GREEN);
    }
}
