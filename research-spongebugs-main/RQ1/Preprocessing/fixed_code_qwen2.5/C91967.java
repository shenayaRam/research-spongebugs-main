package com.sorald;

public class C91967 {

  private C91967() {
    // Private constructor to prevent instantiation from outside
  }

  public static String capAllFirstLetters(String s) {
    String capped = "";
    char prev = ' ';
    for (char c : s.toCharArray()) {
      if (Character.isWhitespace(prev)) {
        // Convert character to uppercase and add it to the result string
        capped += Character.toUpperCase(c);
      } else {
        // Add the original character to the result string without any modifications
        capped += c;
      }
      prev = c;
    }
    return capped;
  }
}