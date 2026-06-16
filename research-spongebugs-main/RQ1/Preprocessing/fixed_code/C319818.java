package com.sorald;

import java.util.Date;

public class C319818 {

    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C319818() {
        // Private constructor is not allowed and might cause issues.
    }

    private static int getSecLastDigit(int num) {
        return (num / 10) % 10;
    }

    public static void main(String[] args) {
        Date date = new Date();
        int lastSecond = getSecLastDigit(date.getTime());
        System.out.println("The last second is: " + lastSecond);
    }
}