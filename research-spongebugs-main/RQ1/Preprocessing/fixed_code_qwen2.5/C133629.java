package com.sorald;

public class C133629 {
    // <end issue>

    public static boolean checkGrades(String grades, char someGrade, int times) {
        int counter=0;
        for (int k=0;k<grades.length();k++) {
            if (grades.charAt(k)==someGrade) counter++;
            if (counter>=times) return true;            
        }
        return false;
    }

}