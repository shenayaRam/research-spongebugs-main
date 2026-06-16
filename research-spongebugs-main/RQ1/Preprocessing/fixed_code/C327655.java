package com.sorald;

public class C327655 {
    private int num; // This is private to prevent direct access from outside the class

    // Constructor to initialize num with a value
    public C327655(int num) {
        this.num = num;
    }

    private static void decimalToHex(int num) {
        String output = "";
        while (num != 0) {
            int remainder = num % 16; // Calculate the remainder
            output = returnHex(remainder) + output; // Convert remainder to hex and append to result
            num /= 16; // Divide num by 16 to process next digit
        }
        System.out.println(output);
    }

    private static String returnHex(int number) {
        switch (number) {
            case 15:
                return "F";
            case 14:
                return "E";
            case 13:
                return "D";
            case 12:
                return "C";
            case 11:
               return "B";
            case 10:
                return "A";
            default:
                return "" + number;
        }
    }

    public static void main(String[] args) {
        // Create an instance of C327655 with a value
        C327655 c327655 = new C327655(190);
        c327655.decimalToHex(); // Call the method to convert 190 to hexadecimal
    }
}