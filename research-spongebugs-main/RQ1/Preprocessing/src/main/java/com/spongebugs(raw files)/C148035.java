package com.sorald;
public class C148035{
  public static String pattern(int number) {
    String textValue = String.valueOf(number);
    StringBuilder sb = new StringBuilder(textValue);
    String reversedTextValue = sb.reverse().toString();

    StringBuilder result = new StringBuilder();
    for(int i = 0; i < reversedTextValue.length(); i++) {
      result.append(i % 3 == 0 ? "." + reversedTextValue.charAt(i) : reversedTextValue.charAt(i));
    }

    return result.reverse().toString().substring(0, result.length() - 1);
  }

}
