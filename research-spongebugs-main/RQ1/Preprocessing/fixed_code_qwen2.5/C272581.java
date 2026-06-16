package com.sorald;
public class C272581 {
  public double divide(int numerator, int denominator) {
    try {
      return numerator / denominator;
    } catch (ArithmeticException e) {
      return Double.NaN;
    }
  }
}