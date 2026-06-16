package com.sorald;

public class C216352 {
  private C216352() {
    throw new UnsupportedOperationException("Constructor is not allowed.");
  }

  // <end issue>
  public static int getMinValue(int[] numbers) {
    int minValue = numbers[0];
    for (int i = 1; i < numbers.length; i++) {
      if (numbers[i] < minValue) {
        minValue = numbers[i];
      }
    }
    return minValue;
  }
}