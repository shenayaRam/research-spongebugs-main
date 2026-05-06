package com.sorald;
public class C4784{
public static String reverseWord(String str) {
  int len = str.length();
  String reverse = "", temp = " ";

  for (int i = 0; i < len; i++) {
    if (str.charAt(i) != ' ') {
      temp.append(str.charAt(i));
    } else if (str.charAt(i) == ' ' || i == len) {
      if (i + 1 < len) {
        for (int j = temp.length() - 1; j >= 0; j--) { // reverse
          reverse.append(temp.charAt(j)); // append in reverse
        }
        temp = new StringBuilder(" ");
      } else {
        temp = new StringBuilder("");
      }
    }
  }
  for (int j = temp.length() - 1; j >= 0; j--) { // reverse
    reverse.append(temp.charAt(j)); // append in reverse
  }
  return reverse.toString();
}

}
