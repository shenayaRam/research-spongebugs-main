package com.sorald;
public class C315515{
private C315515() {
  // Private constructor to prevent instantiation from outside the class
}

public static boolean allPositive(double[] arr) {
  for (int i = 0; i < arr.length; i++) {
    if(arr[i] < 0)
    {
      return false;
    }
  }
  return true;
}