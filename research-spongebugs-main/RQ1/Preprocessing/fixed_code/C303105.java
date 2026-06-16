package com.sorald;

public class C303105 {

  // <end issue>
  private static String swap(String str, char one, char two) {
    char[] chars = str.toCharArray();
    for (int i = 0; i < chars.length; i++) {
      if (chars[i] == one) {
        chars[i] = two;
      } else if (chars[i] == two) {
        chars[i] = one;
      }
    }
    return String.valueOf(chars);
  }

}