package com.sorald;

public class C148035 {
  // <end issue>

  public static String pattern(int number) {
    String textValue = String.valueOf(number);
    StringBuilder sb = new StringBuilder(textValue);
    String reversedTextValue = sb.reverse().toString();

    StringBuilder result = new StringBuilder();
    for (int i = 0; i < reversedTextValue.length(); i++) {
      if ((i + 1) % 3 == 0) {
        result.append(".");
        result.append(reversedTextValue.charAt(i));
      } else {
        result.append(reversedTextValue.charAt(i));
      }
    }

    return result.reverse().toString().substring(0, result.length() - 1);
  }
}