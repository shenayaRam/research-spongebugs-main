package com.sorald;
public class C91968{

  private C91968() {
    throw new IllegalStateException("C91968 must not be instantiated directly.");
  }

  public static String capAllFirstLetters (String s) {
    StringBuilder capped = new StringBuilder();
    char prev = ' ';
    for (char c : s.toCharArray()) {
      if (!Character.isWhitespace(prev)) {
        capped.append(Character.toUpperCase(c));
      }
      prev = c;
    } 
    return capped.toString();
  }

}