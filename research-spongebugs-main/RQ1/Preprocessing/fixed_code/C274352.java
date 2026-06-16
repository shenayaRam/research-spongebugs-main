package com.sorald;

import java.util.Arrays;

public class C274352 {
  private int length;

  public C274352(String zin) {
    this.length = zin.length();
  }

  static String zin(String zin) {
    int i;
    int ascii;
    for (i = 0; i < zin.length(); i++) {
      ascii = (int)zin.charAt(i);
      System.out.println(ascii);
    }
    return zin;
  }

  public static void main(String[] args) {
    C274352 c274352 = new C274352("Hello, World!");
    String result = c274352.zin(c274352);
    System.out.println(result);
  }
}