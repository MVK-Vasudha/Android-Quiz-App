package com.example.quizapp;

public class QuestionAnswer {

    public static String question []={
            "What is 10+26 ?",
            "Who invented Telephone?",
            "What is 12*9 ?",
            "Who is the founder of SpaceX?",
            "In the given options, which is the Example of System Software?"
    };

    public static String choices [][]={
            {"32", "42", "36", "38"},
            {"Graham Bell", "Einstein", "Edison", "None of the above"},
            {"96", "84", "102", "108"},
            {"Jeff Bezos", "Elon Musk", "Steve Jobs", "Bill Gates"},
            {"Windows", "Linux", "MacOS", "All of the above"}
    };

    public static String correctAnswers []={
            "36",
            "Graham Bell",
            "108",
            "Elon Musk",
            "All of the above"
    };

    public static String explanations []={
            "10 + 26 equals 36.",
            "Alexander Graham Bell invented the telephone in 1876.",
            "12 multiplied by 9 equals 108.",
            "Elon Musk founded SpaceX in 2002.",
            "Windows, Linux, and macOS are all examples of system software."
    };
}
