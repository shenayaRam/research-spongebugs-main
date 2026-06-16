package com.sorald;


import java.util.*;

public class Tg {

public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    String grade;
    System.out.print("Enter a letter grade: ");
    grade = in.nextLine();
    double gpa = 0.0;
    boolean bad_entry = false;
    int entered_grade_len = grade.length();
    // Verify entered content
    if (entered_grade_len <= 2 && entered_grade_len > 0) {
        if((grade.substring(0).toUpperCase() == "A") ||
           (grade.substring(0).toUpperCase() == "B") ||
           (grade.substring(0).toUpperCase() == "C") ||
           (grade.substring(0).toUpperCase() == "D") ||
           (grade.substring(0).toUpperCase() == "F"))
        {
            switch(entered_grade_len)
            {
            case 2:
                if((grade.substring(1) == "+") ||
                   (grade.substring(0).toUpperCase() == "-"))
                break;
            default:
                bad_entry = true;
                break;
            }

        }
    }
    if(bad_entry)
    {
        System.out.println("Usage: Enter grades in the normal spectrum from A(+/-) to F");
        System.out.println("eg: A+, B-, D+, C, F...");
        return;
    }
    String lettergrade = grade.substring(0,1).toString().toUpperCase();
    switch (lettergrade) {
    case "A":
        gpa = 4.0;
        break;
    case "B":
        gpa = 3.0;
        break;
    case "C":
        gpa = 2.0;
        break;
    case "D":
        gpa = 1.0;
        break;
    case "F":
        gpa = 0.0;
        break;
    default:
        break;
    }
    if (grade.length() > 1) {
        lettergrade = grade.substring(1, 2);
        switch (lettergrade) {
        case "+":
            if (gpa <= 3 && gpa >= 1.0)
                gpa += 0.3;
            break;
        case "-":
            if (gpa <= 4 && gpa >= 1.0)
                gpa -= 0.3;
            break;
        default:
            break;
        }
    }
    System.out.println(gpa);
    in.close();
}
}

