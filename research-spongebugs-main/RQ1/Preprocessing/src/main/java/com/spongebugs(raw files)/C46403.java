package com.sorald;
public class C46403{
private static boolean[] anArray;
static {
  final int size = 10;
  anArray = new boolean[size];
  for (int i = 0; i < size; i++) {
    anArray[i] = true;
  }
}

public static boolean[] getArray() {
  return anArray;
}

}
