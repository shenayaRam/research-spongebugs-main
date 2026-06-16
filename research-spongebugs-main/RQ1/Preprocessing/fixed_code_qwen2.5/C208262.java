package com.sorald;
import java.util.*;

public class C208262 {
    private C208262() {
        throw new IllegalArgumentException("this is a private constructor");
    }
    
    public static char determineGrade(float grade) {
        if (grade >= 90 && grade <= 100) {
            return 'A';
        } else if (grade >= 80 && grade <= 89) {
            return 'B';
        } else if (grade >= 70 && grade <= 79) {
            return 'C';
        } else if (grade >= 60 && grade <= 79) {
            return 'D';
        } else if (grade >= 0 && grade <= 59) {
            return 'F';
        } else {
            throw new IllegalArgumentException("grade is out of range: " + grade);
        }
    }
}