package com.sorald;
public class C69 {
    public String weekdaygen(String s) {
        // Move the "Mon" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Mon")) {
            s = s.replace("mon", "MONDAY");
        }
        // Move the "Tue" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Tue")) {
            s = s.replace("Tue", "TUESDAY");
        }
        // Move the "Wed" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Wed")) {
            s = s.replace("Wed", "WEDNESDAY");
        }
        // Move the "Thu" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Thu")) {
            s = s.replace("Thu", "THURSDAY");
        }
        // Move the "Fri" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Fri")) {
            s = s.replace("Fri", "FRIDAY");
        }
        // Move the "Sat" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Sat")) {
            s = s.replace("Sat", "SATURDAY");
        }
        // Move the "Sun" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if (!s.equals("Sun")) {
            s = s.replace("Sun", "SUNDAY");
        }
        return s;

    }
}