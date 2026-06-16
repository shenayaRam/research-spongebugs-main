package com.sorald;

public class C275896 {
  // <end issue>
  public static String everyNth(String str, int n) {
    String result = "";
    for (int i = 0; i < str.length(); i++) {
      if ((i - 1) % n == 0 && i != 0) 
        result += str.charAt(i);
    }
    return result;
  }
}