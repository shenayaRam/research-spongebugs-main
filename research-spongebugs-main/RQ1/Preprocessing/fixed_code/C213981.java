package com.sorald;

public class C213981 {
  // <end issue>

  private C213981() {
    // Private constructor to prevent instantiation
  }

  public static boolean checkStatus(Integer a) {
    if (a.equals(new Integer(10))) {
      return true;
    }
    return false;
  }
}