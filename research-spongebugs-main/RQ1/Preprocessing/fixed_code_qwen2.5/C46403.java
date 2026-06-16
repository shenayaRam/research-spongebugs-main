package com.sorald;
private final int size;
static {
  final int arraySize = 10; // Assuming we want the size of the array to be 10
  anArray = new boolean[arraySize];
  for (int i = 0; i < arraySize; i++) {
    anArray[i] = true;
  }
}

public static boolean[] getArray() {
  return anArray;
}