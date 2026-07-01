package com.sorald;

public class C103479 {
  public static void main(String[] args) {
    int coefficientNumber = Integer.parseInt(args[0]);

    int[] poly = new int[coefficientNumber];
    for (int i = 0; i < poly.length; i++) {
      poly[i] = 0;
    }
    poly[0] = 1;
    printPoly(poly);
  }

  private static void printPoly(int[] poly) {
    StringBuilder output = new StringBuilder();
    for (int index = 0; index < poly.length; index++) {
      if (poly[index] != 0) {
        if (output.length() == 0) {
          output.append(poly[index]).append("x^").append(poly.length - (index + 1));
        } else {
          output.append(" + ").append("x^").append(poly.length - (index + 1));
        }
      }
    }
    System.out.println(output.toString());
  }
}