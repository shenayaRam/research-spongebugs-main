package com.sorald;
public class C83854{
private static boolean onlyDigits(String in) {
  if (in == null) {
    return false;
  }
  for (char c : in.toCharArray()) {
    if (Character.isDigit(c)) {
      continue;
    }
    return false;
  }
  return true;
}

public static void main(String[] args) {
  System.out.println(onlyDigits("123"));
  System.out.println(onlyDigits("123A"));
}

}
