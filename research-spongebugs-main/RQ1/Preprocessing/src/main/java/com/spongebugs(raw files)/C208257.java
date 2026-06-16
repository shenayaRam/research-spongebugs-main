package com.sorald;
public class C208257{
public static char determineGrade(float grade) {
    char letter = 0;

    if (grade >= 90 && grade <= 100) {
        letter = 'A';
    } else if (grade >= 80 && grade <= 89) {
        letter = 'B';
    } else if (grade >= 70 && grade <= 79) {
        letter = 'C';
    } else if (grade >= 60 && grade <= 79) {
        letter = 'D';
    } else if (grade <= 59) {
        letter = 'F';
    }
    return letter;
}

}
