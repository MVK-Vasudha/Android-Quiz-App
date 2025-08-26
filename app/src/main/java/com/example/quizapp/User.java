package com.example.quizapp;

public class User {
    public String name;
    public String roll;
    public String email;
    public int score;

    // Default constructor required for Firebase
    public User() {}

    // Constructor with all fields
    public User(String name, String roll, String email, int score) {
        this.name = name;
        this.roll = roll;
        this.email = email;
        this.score = score;
    }

    // Constructor with default score = 0
    public User(String name, String roll, String email) {
        this.name = name;
        this.roll = roll;
        this.email = email;
        this.score = 0;
    }

    // Getters
    public String getName() { return name; }
    public String getRoll() { return roll; }
    public String getEmail() { return email; }
    public int getScore() { return score; }

    // Optional: Setters
    public void setName(String name) { this.name = name; }
    public void setRoll(String roll) { this.roll = roll; }
    public void setEmail(String email) { this.email = email; }
    public void setScore(int score) { this.score = score; }
}
