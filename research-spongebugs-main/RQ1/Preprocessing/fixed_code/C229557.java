package com.sorald;

public class C229557 {
  // <end issue>
  static int divFactorials(int n, int k) {

    int result = 1;
    for (int i = n; i > k; i--)
    {
      result *= i;
    }
    return result;
  }

}