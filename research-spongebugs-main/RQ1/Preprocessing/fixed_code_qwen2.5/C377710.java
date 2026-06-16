package com.sorald;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.InputMismatchException;

public class C377710 {
    private C377710() {
        throw new RuntimeException("This is a private constructor");
    }

    public static int stringToInt(String s) {
        try {
            return Integer.valueOf(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input = br.readLine();
        if (input != null) {
            int result = stringToInt(input);
            System.out.println("The integer value is: " + result);
        } else {
            System.out.println("No input provided.");
        }
    }
}