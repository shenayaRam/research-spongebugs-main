package com.sorald;
public class C17203{
public static void main(String[] args) {
    System.out.println(generateCodeFromEmail("abc"));
}

public static String generateCodeFromEmail(String email) {
    String emailSubstring = email.substring(0, Math.min(6, email.length())).toLowerCase();
    char[] chars = new char[emailSubstring.length()];
    email.getChars(0, emailSubstring.length(), chars, 0);
    int strotel = 5;
    int result = 1;

    for (char c : chars) {
        result *= ((int) c - 96) * strotel;
    }
    return String.valueOf(result);
}

}
