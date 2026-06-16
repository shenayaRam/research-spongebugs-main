package com.sorald;
public class C138017 {
  private int a, b;
  public C138017(int a, int b) { // Use an array to store values
    this.a = a;
    this.b = b;
  }

  public static int[] my(int a, int b) { // use an array to store values
    int[] arr = new int[4];
    int c = a + b;
    arr[0] = c;

    int d = a * b;
    arr[1] = d;

    int e = a - b;
    arr[2] = e;

    int f = a / b;
    arr[3] = f;

    return arr; // Return values 
  }
}