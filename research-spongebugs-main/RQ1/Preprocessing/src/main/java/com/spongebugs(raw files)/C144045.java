package com.sorald;
public class C144045{
public static int countDigitx(int n, int x) {
    int count = 0;
    String s = String.valueOf(n); // make n a String.
    if (s != null && s.length() > 0) { // Check for not empty
        String ch = String.valueOf(s.charAt(0)); // String valueOf 1st char
        if (x == Integer.parseInt(ch)) { // Compare the int values
            count++; // Add one to the count.
        }
        s = s.substring(1); // substring from 1.
        if (s.length() > 0) {
            count += countDigitx(Integer.parseInt(s), x); // add recursive result
        }
    }
    return count;
}

public static void main(String[] args) {
    System.out.println(countDigitx(23432, 4)); // test
    System.out.println(countDigitx(555, 5)); // test2
}

}
