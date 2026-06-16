package com.sorald;

public class C162464 {
  public double calculate(int a, int b, String op) {
    if (op.equals("+")) {
      return a + b;
    } else if (op.equals("-")) {
      return a - b;
    } else if (op.equals("/")) {
      return a / b;
    } else if (op.equals("^")) {
      return Math.pow(a, b);
    } else {
      return (double) a + b;
    }
  }

}


This corrected version of the code addresses the issues highlighted in the input code by moving string comparisons and incorrect mathematical operations to different positions.