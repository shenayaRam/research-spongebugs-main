package com.sorald;

import java.util.ArrayList;
import java.util.Arrays;

public class C13020 {
  private C13020() {}

  /**
   * Calculates whether 'a' is greater than or equal to 'b'.
   *
   * @param a The first number.
   * @param b The second number.
   * @return true if 'a' is greater than or equal to 'b', false otherwise.
   */
  public static boolean calcGreater(double a, double b) {
    // return (a > b); /* why not a > b? */
    boolean greater = false;
    if (a > b) {
      greater = true;
    }
    if (b > a) {
      greater = false;
    }
    return greater;
  }

  public static void main(String[] args) {
    // Example usage
    double num1 = 3.5;
    double num2 = 2.0;

    boolean result = calcGreater(num1, num2);
    System.out.println("The result is: " + result); // true or false
  }
}