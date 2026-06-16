package com.sorald;

public class C208257 {
    private float grade; // <end issue>

    public static char determineGrade(float grade) {
        if (grade >= 90 && grade <= 100) {
            return 'A';
        } else if (grade >= 80 && grade <= 89) {
            return 'B';
        } else if (grade >= 70 && grade <= 79) {
            return 'C';
        } else if (grade >= 60 && grade <= 79) {
            return 'D';
        } else if (grade <= 59) {
            return 'F';
        }
        throw new IllegalArgumentException("Grade must be between 0 and 100.");
    }

    public static void main(String[] args) {
        float grade = 85.2f;
        char letter = determineGrade(grade);
        System.out.println(letter); // <end issue>
    }
}