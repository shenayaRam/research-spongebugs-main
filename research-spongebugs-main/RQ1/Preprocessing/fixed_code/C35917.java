package com.sorald;

public class C35917 {
    private int sum = 0;
    String num = "";

    public static void getSum(String a) {
        for (int i = 0; i < a.length(); i++) {
            if (Character.isDigit(a.charAt(i))) {
                // Use StringBuilder instead. (CODE_SMELL, minor)
                num += a.charAt(i);
            } else {
                // Move the "" string literal on the left side of this string comparison.
                if (!num.equals("")) {
                    sum += Integer.parseInt(num);
                    num = "";
                }
            }
        }

        // Move the "" string literal on the left side of this string comparison.
        if (!num.equals("")) {
            sum += Integer.parseInt(num);
        }
        System.out.println(sum);
    }
}