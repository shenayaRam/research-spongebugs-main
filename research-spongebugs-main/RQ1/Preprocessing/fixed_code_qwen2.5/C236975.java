package com.sorald;

public class C236975 {

  public static void reverse(String[] list) {
    for (int i = 0; i < list.length / 2; i++) {
      String temp = list[list.length - i - 1];
      list[list.length - i - 1] = list[i];
      list[i] = temp;
    }
  }

}